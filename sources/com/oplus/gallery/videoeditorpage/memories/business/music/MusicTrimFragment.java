package com.oplus.gallery.videoeditorpage.memories.business.music;

import android.content.AsyncQueryHandler;
import android.content.BroadcastReceiver;
import android.content.ContentUris;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AlphabetIndexer;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.SectionIndexer;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.list.COUIListView;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.heytap.addon.util.OplusChangeTextUtil;
import com.oplus.aiunit.vision.k21;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.mz4;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.oed;
import com.oplus.aiunit.vision.rdn;
import com.oplus.aiunit.vision.s3o;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.tge;
import com.oplus.aiunit.vision.tr4;
import com.oplus.aiunit.vision.zl2;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.business.music.GalleryMusicTrimView;
import com.oplus.gallery.videoeditorpage.memories.business.music.MusicTrimFragment;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class MusicTrimFragment extends Fragment implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    public static final String[] S = {"_id", "title", "title_key", "_data", FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM, FFmpegMediaMetadataRetriever.METADATA_KEY_ARTIST, "artist_id", "duration", FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK, GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME};
    public f A;
    public long D;
    public View d;
    public View e;
    public View f;
    public View g;
    public Uri h;
    public g i;
    public e j;
    public boolean l;
    public Cursor m;
    public View p;
    public boolean q;
    public Uri s;
    public String t;
    public MediaPlayer v;
    public Parcelable k = null;
    public int n = -1;
    public String o = "title_key";
    public long r = -1;
    public long u = -1;
    public COUIListView w = null;
    public boolean x = false;
    public AudioFocusRequest y = null;
    public AudioManager z = null;
    public float B = 0.0f;
    public float C = 1.0f;
    public int E = 0;
    public i F = null;
    public final Handler G = new Handler();
    public final h H = new h(this);
    public final a O = new a();
    public final b P = new b();
    public final c Q = new c();
    public boolean R = false;

    /* loaded from: classes11.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            kg8.F("MusicTrimFragment", "onReceive, action=" + action);
            if (action != null) {
                boolean equals = action.equals("android.intent.action.MEDIA_MOUNTED");
                MusicTrimFragment musicTrimFragment = MusicTrimFragment.this;
                if (equals) {
                    musicTrimFragment.M1(null, false);
                } else if (action.equals("android.intent.action.MEDIA_UNMOUNTED")) {
                    musicTrimFragment.R1();
                    ((PanelFragment) musicTrimFragment.getParentFragment()).dismiss();
                    return;
                } else {
                    musicTrimFragment.M1(null, false);
                }
                g gVar = musicTrimFragment.i;
                if (gVar != null) {
                    gVar.notifyDataSetChanged();
                }
            }
        }
    }

    /* loaded from: classes11.dex */
    public class b implements GalleryMusicTrimView.b {
        public b() {
        }

        public final void a(float f, float f2) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            MusicTrimFragment musicTrimFragment = MusicTrimFragment.this;
            if (i >= 0) {
                musicTrimFragment.B = f;
                i iVar = musicTrimFragment.F;
                if (iVar != null) {
                    iVar.g.setText(rdn.b((long) ((int) (musicTrimFragment.B * ((float) musicTrimFragment.D))), musicTrimFragment.getContext()));
                }
                MediaPlayer mediaPlayer = musicTrimFragment.v;
                if (mediaPlayer != null) {
                    if (mediaPlayer.isPlaying()) {
                        musicTrimFragment.N1();
                    }
                    int i2 = (int) (musicTrimFragment.B * ((float) musicTrimFragment.D));
                    if (!musicTrimFragment.R) {
                        musicTrimFragment.v.seekTo(i2);
                    }
                    musicTrimFragment.S1(false);
                }
            }
            if (f2 >= 0.0f) {
                musicTrimFragment.C = f2;
                i iVar2 = musicTrimFragment.F;
                if (iVar2 != null) {
                    iVar2.h.setText(rdn.b((long) ((int) (musicTrimFragment.C * ((float) musicTrimFragment.D))), musicTrimFragment.getContext()));
                }
                MediaPlayer mediaPlayer2 = musicTrimFragment.v;
                if (mediaPlayer2 != null) {
                    if (mediaPlayer2.isPlaying()) {
                        musicTrimFragment.N1();
                    }
                    int i3 = (int) (musicTrimFragment.B * ((float) musicTrimFragment.D));
                    if (!musicTrimFragment.R) {
                        musicTrimFragment.v.seekTo(i3);
                    }
                    musicTrimFragment.S1(false);
                }
            }
        }
    }

    /* loaded from: classes11.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: android.content.Context */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:100:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:58:0x017e  */
        @Override // android.view.View.OnClickListener
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onClick(android.view.View r23) {
            /*
            // Method dump skipped, instructions count: 568
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.memories.business.music.MusicTrimFragment.c.onClick(android.view.View):void");
        }
    }

    /* loaded from: classes11.dex */
    public static class d extends AlphabetIndexer {
        public d(Cursor cursor, int i, String str) {
            super(cursor, i, str);
        }

        @Override // android.widget.AlphabetIndexer
        public final int compare(String str, String str2) {
            String keyFor = MediaStore.Audio.keyFor(str);
            String keyFor2 = MediaStore.Audio.keyFor(str2);
            if (keyFor.startsWith(str2)) {
                return 0;
            }
            return keyFor.compareTo(keyFor2);
        }
    }

    /* loaded from: classes11.dex */
    public static final class e extends AsyncQueryHandler {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<MusicTrimFragment> f15655a;

        public e(MusicTrimFragment musicTrimFragment) {
            super(musicTrimFragment.getActivity().getContentResolver());
            this.f15655a = new WeakReference<>(musicTrimFragment);
        }

        @Override // android.content.AsyncQueryHandler
        public final void onQueryComplete(int i, Object obj, Cursor cursor) {
            MusicTrimFragment musicTrimFragment;
            WeakReference<MusicTrimFragment> weakReference = this.f15655a;
            if (weakReference != null) {
                musicTrimFragment = weakReference.get();
            } else {
                musicTrimFragment = null;
            }
            if (musicTrimFragment == null) {
                return;
            }
            if (!musicTrimFragment.isDetached()) {
                if (cursor == null || cursor.getCount() == 0) {
                    kg8.d("MusicTrimFragment", " updateUnavailableView visible=0");
                    View view = musicTrimFragment.d;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    musicTrimFragment.w.setVisibility(8);
                } else {
                    kg8.d("MusicTrimFragment", " updateUnavailableView visible=8");
                    View view2 = musicTrimFragment.d;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    musicTrimFragment.w.setVisibility(0);
                }
                g gVar = musicTrimFragment.i;
                gVar.i = false;
                gVar.changeCursor(cursor);
                Parcelable parcelable = musicTrimFragment.k;
                if (parcelable != null) {
                    musicTrimFragment.w.onRestoreInstanceState(parcelable);
                    if (musicTrimFragment.l) {
                        musicTrimFragment.w.requestFocus();
                    }
                    musicTrimFragment.l = false;
                    musicTrimFragment.k = null;
                }
            } else if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* loaded from: classes11.dex */
    public interface f {
    }

    /* loaded from: classes11.dex */
    public class g extends SimpleCursorAdapter implements SectionIndexer {
        public final String b;
        public final String c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int j;
        public boolean k;
        public d l;

        /* renamed from: a  reason: collision with root package name */
        public final StringBuilder f15656a = new StringBuilder();
        public boolean i = true;

        public g(Context context, int i, String[] strArr, int[] iArr) {
            super(context, i, null, strArr, iArr);
            this.b = context.getString(R$string.videoeditor_unknown_artist_name);
            this.c = context.getString(R$string.videoeditor_unknown_album_name);
        }

        public final void a(Cursor cursor) {
            d dVar;
            if (cursor != null) {
                this.d = cursor.getColumnIndex("_id");
                this.e = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME);
                this.f = cursor.getColumnIndex(FFmpegMediaMetadataRetriever.METADATA_KEY_ARTIST);
                this.g = cursor.getColumnIndex(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
                this.h = cursor.getColumnIndex("duration");
                int i = this.j;
                MusicTrimFragment musicTrimFragment = MusicTrimFragment.this;
                int i2 = musicTrimFragment.n;
                if (i != i2 || (dVar = this.l) == null) {
                    this.j = i2;
                    int i3 = this.e;
                    if (i2 == 2) {
                        i3 = this.g;
                    } else if (i2 == 3) {
                        i3 = this.f;
                    }
                    this.l = new d(cursor, i3, musicTrimFragment.getResources().getString(R$string.videoeditor_fast_scroll_alphabet));
                } else if (this.k) {
                    dVar.setCursor(cursor);
                }
            }
        }

        @Override // android.widget.SimpleCursorAdapter, android.widget.CursorAdapter
        public final void bindView(View view, Context context, Cursor cursor) {
            boolean z;
            int i;
            MediaPlayer mediaPlayer;
            boolean z2;
            boolean z3;
            int i2;
            i iVar = (i) view.getTag();
            cursor.copyStringToBuffer(this.e, iVar.j);
            CharArrayBuffer charArrayBuffer = iVar.j;
            String str = new String(charArrayBuffer.data, 0, charArrayBuffer.sizeCopied);
            int lastIndexOf = str.lastIndexOf(46);
            TextView textView = iVar.f15658a;
            if (-1 == lastIndexOf) {
                kg8.n("MusicTrimFragment", "can't find filename's extension! name =".concat(str));
                textView.setText(str);
            } else {
                textView.setText(str.substring(0, lastIndexOf));
            }
            StringBuilder sb = this.f15656a;
            sb.delete(0, sb.length());
            String string = cursor.getString(this.g);
            if (string == null || "<unknown>".equals(string)) {
                sb.append(this.c);
            } else {
                sb.append(string);
            }
            sb.append("-");
            String string2 = cursor.getString(this.f);
            if (string2 == null || "<unknown>".equals(string2)) {
                sb.append(this.b);
            } else {
                sb.append(string2);
            }
            int length = sb.length();
            if (iVar.k.length < length) {
                iVar.k = new char[length];
            }
            sb.getChars(0, length, iVar.k, 0);
            iVar.b.setText(iVar.k, 0, length);
            long j = cursor.getLong(this.d);
            MusicTrimFragment musicTrimFragment = MusicTrimFragment.this;
            if (j == musicTrimFragment.r) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            iVar.d.setVisibility(i);
            iVar.e.setVisibility(i);
            iVar.c.setText(" - " + rdn.b(cursor.getLong(this.h), musicTrimFragment.getContext()));
            if (i == 0) {
                StringBuilder sb2 = new StringBuilder("isPlaying->");
                MediaPlayer mediaPlayer2 = musicTrimFragment.v;
                if (mediaPlayer2 == null || !mediaPlayer2.isPlaying()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                sb2.append(z2);
                sb2.append(",mSelectedViewHolder == viewHolder->");
                if (musicTrimFragment.F == iVar) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                mz4.c(sb2, z3, "MusicTrimFragment");
                musicTrimFragment.F = iVar;
                iVar.g.setText(rdn.b((long) ((int) (musicTrimFragment.B * ((float) musicTrimFragment.D))), musicTrimFragment.getContext()));
                iVar.h.setText(rdn.b((long) ((int) (musicTrimFragment.C * ((float) musicTrimFragment.D))), musicTrimFragment.getContext()));
                MediaPlayer mediaPlayer3 = musicTrimFragment.v;
                if (mediaPlayer3 != null) {
                    i2 = mediaPlayer3.getCurrentPosition();
                } else {
                    i2 = 0;
                }
                long j2 = cursor.getLong(this.h);
                float f = musicTrimFragment.B;
                float f2 = musicTrimFragment.C;
                GalleryMusicTrimView galleryMusicTrimView = iVar.f;
                galleryMusicTrimView.getClass();
                StringBuilder sb3 = new StringBuilder("Playing->setTrimStatus() duration:");
                sb3.append(j2);
                sb3.append(", leftTrim = ");
                zl2.a(sb3, f, ", rightTrim = ", f2, ",mWidth->");
                sb3.append(galleryMusicTrimView.q);
                kg8.d("GalleryMusicTrimView", sb3.toString());
                galleryMusicTrimView.k = j2;
                galleryMusicTrimView.o = f;
                galleryMusicTrimView.p = f2;
                float f3 = (float) galleryMusicTrimView.q;
                galleryMusicTrimView.l = f * f3;
                galleryMusicTrimView.m = f2 * f3;
                galleryMusicTrimView.n = (int) ((((float) i2) / ((float) j2)) * f3);
                galleryMusicTrimView.postInvalidate();
            }
            ImageView imageView = iVar.i;
            imageView.setClickable(z);
            if (!z || (mediaPlayer = musicTrimFragment.v) == null || !mediaPlayer.isPlaying()) {
                imageView.setSelected(false);
                imageView.setContentDescription(musicTrimFragment.getString(R$string.videoeditor_editor_play_description));
                return;
            }
            imageView.setSelected(true);
            imageView.setContentDescription(musicTrimFragment.getString(R$string.videoeditor_editor_pause_description));
        }

        @Override // android.widget.CursorAdapter
        public final void changeCursor(Cursor cursor) {
            super.changeCursor(cursor);
            MusicTrimFragment musicTrimFragment = MusicTrimFragment.this;
            musicTrimFragment.m = cursor;
            a(cursor);
            this.k = true;
            if (!musicTrimFragment.q) {
                musicTrimFragment.q = true;
                musicTrimFragment.p.setVisibility(8);
            }
        }

        @Override // android.widget.SectionIndexer
        public final int getPositionForSection(int i) {
            kg8.B("MusicTrimFragment", "getPositionForSection mIndexer =" + this.l);
            Cursor cursor = getCursor();
            if (cursor == null) {
                return 0;
            }
            a(cursor);
            this.k = false;
            return this.l.getPositionForSection(i);
        }

        @Override // android.widget.SectionIndexer
        public final int getSectionForPosition(int i) {
            return 0;
        }

        @Override // android.widget.SectionIndexer
        public final Object[] getSections() {
            d dVar = this.l;
            if (dVar != null) {
                return dVar.getSections();
            }
            return null;
        }

        @Override // android.widget.Adapter, android.widget.BaseAdapter
        public final boolean isEmpty() {
            if (this.i) {
                return false;
            }
            return super.isEmpty();
        }

        @Override // android.widget.CursorAdapter, android.widget.ResourceCursorAdapter
        public final View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
            View newView = super.newView(context, cursor, viewGroup);
            newView.setTag(new i(MusicTrimFragment.this, newView));
            return newView;
        }

        @Override // android.widget.CursorAdapter
        public final Cursor runQueryOnBackgroundThread(CharSequence charSequence) {
            return MusicTrimFragment.this.M1(charSequence.toString(), true);
        }
    }

    /* loaded from: classes11.dex */
    public static final class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<MusicTrimFragment> f15657a;

        public h(MusicTrimFragment musicTrimFragment) {
            this.f15657a = new WeakReference<>(musicTrimFragment);
        }

        @Override // java.lang.Runnable
        public final void run() {
            MusicTrimFragment musicTrimFragment = this.f15657a.get();
            if (musicTrimFragment != null) {
                String[] strArr = MusicTrimFragment.S;
                musicTrimFragment.T1(false);
            }
        }
    }

    /* loaded from: classes11.dex */
    public class i {

        /* renamed from: a  reason: collision with root package name */
        public final TextView f15658a;
        public final TextView b;
        public final TextView c;
        public final COUIButton d;
        public final LinearLayout e;
        public final GalleryMusicTrimView f;
        public final TextView g;
        public final TextView h;
        public final ImageView i;
        public final CharArrayBuffer j = new CharArrayBuffer(100);
        public char[] k = new char[200];

        public i(MusicTrimFragment musicTrimFragment, View view) {
            this.f15658a = (TextView) view.findViewById(R$id.tv_line1);
            this.b = (TextView) view.findViewById(R$id.tv_line2);
            COUIButton cOUIButton = (COUIButton) view.findViewById(R$id.use_music_btn);
            this.d = cOUIButton;
            cOUIButton.setTextSize(0, (float) ((int) OplusChangeTextUtil.getSuitableFontSize(cOUIButton.getTextSize(), musicTrimFragment.getResources().getConfiguration().fontScale, tge.f10344a)));
            c cVar = musicTrimFragment.Q;
            cOUIButton.setOnClickListener(cVar);
            this.c = (TextView) view.findViewById(R$id.music_duration);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.play_control);
            this.e = linearLayout;
            linearLayout.setOnClickListener(cVar);
            ImageView imageView = (ImageView) view.findViewById(R$id.image_play);
            this.i = imageView;
            imageView.setOnClickListener(cVar);
            GalleryMusicTrimView galleryMusicTrimView = (GalleryMusicTrimView) view.findViewById(R$id.trim_progress);
            this.f = galleryMusicTrimView;
            galleryMusicTrimView.setSlowMotionChangeListener(musicTrimFragment.P);
            this.g = (TextView) view.findViewById(R$id.left_time);
            this.h = (TextView) view.findViewById(R$id.right_time);
        }
    }

    public final Cursor M1(String str, boolean z) {
        kg8.d("MusicTrimFragment", "doQuery, sync=" + z + ", filter=" + str);
        this.j.cancelOperation(42);
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        sb.append("title != ''");
        if (str != null) {
            String[] split = str.split(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            for (int i2 = 0; i2 < split.length; i2++) {
                sb.append(" AND artist_key||album_key||title_key LIKE ?");
                arrayList.add("%" + MediaStore.Audio.keyFor(split[i2]) + '%');
            }
        }
        sb.append(" AND mime_type IN (");
        String[] strArr = tr4.f10480a;
        for (int i3 = 0; i3 < 9; i3++) {
            String str2 = strArr[i3];
            sb.append("?,");
            arrayList.add(str2);
        }
        sb.delete(sb.length() - 1, sb.length());
        sb.append(")");
        sb.append(" AND ");
        sb.append("duration >= 3000");
        kg8.d("MusicTrimFragment", "doQuery, sync=" + z + ", argsList=" + arrayList + ", where=" + ((Object) sb));
        String[] strArr2 = new String[arrayList.size()];
        arrayList.toArray(strArr2);
        String[] strArr3 = S;
        if (z) {
            try {
                return getContext().getContentResolver().query(this.h, strArr3, sb.toString(), strArr2, this.o);
            } catch (UnsupportedOperationException e2) {
                kg8.d("MusicTrimFragment", "doQuery, ex=" + e2);
                return null;
            }
        } else {
            this.i.i = true;
            this.j.startQuery(42, null, this.h, strArr3, sb.toString(), strArr2, this.o);
            return null;
        }
    }

    public final void N1() {
        if (!this.R) {
            this.v.pause();
        } else {
            kg8.n("MusicTrimFragment", "pausePlayer, isPlayerError is true ");
        }
    }

    public final void O1() {
        this.s = null;
        this.t = null;
        this.r = -1;
        this.u = -1;
        R1();
        COUIListView cOUIListView = this.w;
        if (cOUIListView != null) {
            cOUIListView.post(new s3o(this, 12));
        }
    }

    public final void P1(boolean z) {
        if (z) {
            this.p.setVisibility(0);
            this.e.setVisibility(0);
            this.f.setVisibility(0);
            return;
        }
        this.p.setVisibility(8);
        this.e.setVisibility(8);
        this.f.setVisibility(8);
    }

    public final void Q1() {
        if (!this.R) {
            this.v.start();
        } else {
            kg8.n("MusicTrimFragment", "startPlayer, isPlayerError is true ");
        }
    }

    public final void R1() {
        if (this.v != null) {
            this.G.removeCallbacks(this.H);
            if (!this.R) {
                this.v.stop();
            } else {
                kg8.n("MusicTrimFragment", "stopPlayer, isPlayerError is true ");
            }
            this.v.release();
            this.v = null;
            this.u = -1;
        }
    }

    public final void S1(boolean z) {
        i iVar = this.F;
        if (iVar != null) {
            ImageView imageView = iVar.i;
            if (z) {
                imageView.setSelected(true);
                imageView.setContentDescription(getString(R$string.videoeditor_editor_pause_description));
                return;
            }
            imageView.setSelected(false);
            imageView.setContentDescription(getString(R$string.videoeditor_editor_play_description));
        }
    }

    public final void T1(boolean z) {
        MediaPlayer mediaPlayer = this.v;
        if (mediaPlayer != null && this.F != null) {
            int currentPosition = mediaPlayer.getCurrentPosition();
            Handler handler = this.G;
            h hVar = this.H;
            if (!z) {
                float f2 = this.C;
                float f3 = (float) this.D;
                if (currentPosition <= ((int) (f2 * f3)) - 100) {
                    if (f3 != 0.0f) {
                        GalleryMusicTrimView galleryMusicTrimView = this.F.f;
                        galleryMusicTrimView.n = (int) ((((float) currentPosition) / f3) * ((float) galleryMusicTrimView.q));
                        galleryMusicTrimView.invalidate();
                    }
                    handler.removeCallbacks(hVar);
                    handler.postDelayed(hVar, 100);
                    return;
                }
            }
            int i2 = (int) (this.B * ((float) this.D));
            sum.a("updatePlayPos = seekTo --> ", i2, "MusicTrimFragment", null);
            if (!this.R) {
                this.v.seekTo(i2);
            }
            N1();
            GalleryMusicTrimView galleryMusicTrimView2 = this.F.f;
            galleryMusicTrimView2.n = (int) ((((float) i2) / ((float) this.D)) * ((float) galleryMusicTrimView2.q));
            galleryMusicTrimView2.invalidate();
            this.F.g.setText(rdn.b((long) i2, getContext()));
            S1(false);
            handler.removeCallbacks(hVar);
        }
    }

    public final void U1() {
        Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        long j = this.m.getLong(this.m.getColumnIndex("_id"));
        this.s = ContentUris.withAppendedId(uri, j);
        this.r = j;
        this.t = this.m.getString(this.m.getColumnIndex("_data"));
        if (j != this.u || this.v == null) {
            R1();
            this.R = false;
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.v = mediaPlayer;
            try {
                mediaPlayer.setDataSource(getContext(), this.s);
                this.v.setOnCompletionListener(this);
                this.v.setOnErrorListener(this);
                AudioAttributes build = new AudioAttributes.Builder().setLegacyStreamType(3).build();
                if (!this.x) {
                    this.v.setAudioAttributes(build);
                    this.x = true;
                }
                this.v.prepare();
                this.v.setWakeMode(getContext(), 1);
                kg8.d("MusicTrimFragment", "get Focus");
                if (this.y == null) {
                    this.y = new AudioFocusRequest.Builder(2).setAudioAttributes(build).setOnAudioFocusChangeListener(new oed(this, 0)).build();
                }
                AudioManager audioManager = this.z;
                if (audioManager != null) {
                    audioManager.requestAudioFocus(this.y);
                }
                Q1();
                this.D = (long) this.v.getDuration();
                T1(false);
                S1(true);
                this.u = j;
                this.w.invalidateViews();
            } catch (Exception e2) {
                R1();
                this.w.invalidateViews();
                kim.g(R$string.videoeditor_notif_not_supported);
                VideoEditorTrackerHelper.a("2", "3");
                kg8.K("MusicTrimFragment", "Unable to play track", e2);
            }
        } else {
            R1();
            this.w.invalidateViews();
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        mz4.c(new StringBuilder("onCompletion isPlayerError = "), this.R, "MusicTrimFragment");
        if (this.v == mediaPlayer && !this.R) {
            T1(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        int i2;
        COUIThemeOverlay.getInstance().applyThemeOverlays(getActivity());
        if (bundle != null) {
            this.s = (Uri) bundle.getParcelable("android.intent.extra.ringtone.EXISTING_URI");
            this.t = bundle.getString("music_file_path");
            this.k = bundle.getParcelable("liststate");
            this.l = bundle.getBoolean("focused");
        } else if (getArguments() != null) {
            this.s = (Uri) getArguments().getParcelable("android.intent.extra.ringtone.EXISTING_URI");
        }
        this.h = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        Uri uri = this.s;
        if (uri != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            String encodedPath = this.s.getEncodedPath();
            int lastIndexOf = encodedPath.lastIndexOf(47);
            if (lastIndexOf >= 0) {
                encodedPath = encodedPath.substring(0, lastIndexOf);
            }
            buildUpon.encodedPath(encodedPath);
            if (buildUpon.build().equals(this.h)) {
                this.r = ContentUris.parseId(this.s);
            }
        }
        View inflate = layoutInflater.inflate(R$layout.videoeditor_video_editor_music_picker, (ViewGroup) null, false);
        getResources().getDimensionPixelSize(R$dimen.video_editor_music_pick_list_padding_top);
        COUIListView cOUIListView = (COUIListView) inflate.findViewById(16908298);
        this.w = cOUIListView;
        cOUIListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.oplus.aiunit.vision.ped
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i3, long j) {
                MusicTrimFragment musicTrimFragment = MusicTrimFragment.this;
                musicTrimFragment.E = i3;
                musicTrimFragment.F = (MusicTrimFragment.i) view.getTag();
                musicTrimFragment.m.moveToPosition(i3);
                if (musicTrimFragment.F.e.getVisibility() != 0) {
                    GalleryMusicTrimView galleryMusicTrimView = musicTrimFragment.F.f;
                    galleryMusicTrimView.l = 0.0f;
                    galleryMusicTrimView.m = (float) galleryMusicTrimView.q;
                    galleryMusicTrimView.n = 0;
                    musicTrimFragment.B = 0.0f;
                    musicTrimFragment.C = 1.0f;
                    musicTrimFragment.U1();
                    musicTrimFragment.w.post(new k1m(i3, 1, musicTrimFragment));
                }
            }
        });
        this.w.setItemsCanFocus(false);
        this.w.setTextFilterEnabled(true);
        this.w.setSaveEnabled(false);
        this.w.setVerticalFadingEdgeEnabled(false);
        this.w.setNestedScrollingEnabled(true);
        g gVar = new g(getContext(), R$layout.videoeditor_video_editor_music_picker_item, new String[0], new int[0]);
        this.i = gVar;
        this.w.setAdapter((ListAdapter) gVar);
        this.d = inflate.findViewById(R$id.empty_page_view);
        this.p = inflate.findViewById(R$id.video_editor_loading_page);
        this.e = inflate.findViewById(R$id.loading_process);
        this.f = inflate.findViewById(R$id.loading_progress_tip);
        View findViewById = inflate.findViewById(R$id.loading_manual);
        this.g = findViewById;
        findViewById.setVisibility(8);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MEDIA_EJECT");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
        intentFilter.addAction("android.intent.action.MEDIA_SHARED");
        intentFilter.addDataScheme(BusinessConstants.AI_RECALL_RESOURCE_FILE);
        nf2.f7573a.getClass();
        nf2.g(getActivity(), this.O, intentFilter, (String) k21.f6130a.getValue(), 0);
        this.j = new e(this);
        this.z = (AudioManager) getContext().getApplicationContext().getSystemService("audio");
        if (bundle == null) {
            i2 = 1;
        } else {
            i2 = bundle.getInt("sortMode", 1);
        }
        if (i2 != this.n) {
            if (i2 == 1) {
                this.n = i2;
                this.o = "title_key";
            } else if (i2 == 2) {
                this.n = i2;
                this.o = "album_key ASC, track ASC, title_key ASC";
            } else if (i2 == 3) {
                this.n = i2;
                this.o = "artist_key ASC, album_key ASC, track ASC, title_key ASC";
            }
        }
        ((PanelFragment) getParentFragment()).setDialogOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.ned
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i3, KeyEvent keyEvent) {
                String[] strArr = MusicTrimFragment.S;
                MusicTrimFragment musicTrimFragment = MusicTrimFragment.this;
                musicTrimFragment.getClass();
                if (keyEvent.getAction() != 1) {
                    return false;
                }
                kg8.d("MusicTrimFragment", "onKeyUp() keyCode = " + i3);
                if (e8k.g()) {
                    kg8.d("MusicTrimFragment", "onKeyUp() isFastDoubleClick  return");
                    return false;
                }
                MediaPlayer mediaPlayer = musicTrimFragment.v;
                if (mediaPlayer == null || musicTrimFragment.u == -1) {
                    kg8.d("MusicTrimFragment", "onKeyUp() mMediaPlayer == null or mPlayingId == -1, return");
                    return false;
                }
                if (!(i3 == 79 || i3 == 85)) {
                    if (i3 == 86) {
                        if (mediaPlayer.isPlaying()) {
                            musicTrimFragment.N1();
                            musicTrimFragment.S1(false);
                        }
                        return true;
                    } else if (!(i3 == 126 || i3 == 127)) {
                        return false;
                    }
                }
                if (mediaPlayer.isPlaying()) {
                    musicTrimFragment.N1();
                    musicTrimFragment.S1(false);
                } else {
                    musicTrimFragment.T1(false);
                    musicTrimFragment.Q1();
                    musicTrimFragment.S1(true);
                }
                return true;
            }
        });
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        kg8.F("MusicTrimFragment", "onDestroy");
        try {
            nf2 nf2 = nf2.f7573a;
            FragmentActivity activity = getActivity();
            a aVar = this.O;
            nf2.getClass();
            nf2.i(activity, aVar);
        } catch (Exception e2) {
            kg8.e("MusicTrimFragment", "unRegisterBroadcast, e=" + e2, null);
        }
        this.x = false;
        super.onDestroy();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        kg8.d("MusicTrimFragment", "onError what = " + i2 + ", extra = " + i3);
        this.R = true;
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        AudioFocusRequest audioFocusRequest;
        super.onPause();
        kg8.B("MusicTrimFragment", "onPause");
        this.w.invalidateViews();
        if (this.v != null) {
            N1();
        }
        AudioManager audioManager = this.z;
        if (audioManager != null && (audioFocusRequest = this.y) != null) {
            audioManager.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        kg8.d("MusicTrimFragment", "onResume");
        this.u = -1;
        this.w.invalidateViews();
        P1(true);
        M1(null, false);
        P1(false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("liststate", this.w.onSaveInstanceState());
        bundle.putBoolean("focused", this.w.hasFocus());
        bundle.putInt("sortMode", this.n);
        bundle.putString("music_file_path", this.t);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        kg8.B("MusicTrimFragment", "onStop");
        R1();
        g gVar = this.i;
        if (gVar != null) {
            gVar.i = true;
            gVar.changeCursor(null);
        }
    }
}
