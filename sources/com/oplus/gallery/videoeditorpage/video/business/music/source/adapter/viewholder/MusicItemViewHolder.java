package com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.viewholder;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.bbb;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.u4c;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView;
import com.oplus.gallery.videoeditorpage.common.ui.SuitableTextView;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicListItemBinding;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;
import com.oplus.gallery.videoeditorpage.widget.RoundProgressView;

/* loaded from: classes11.dex */
public class MusicItemViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    public static final int m = R$drawable.videoeditor_music_item_poster_default;

    /* renamed from: a  reason: collision with root package name */
    public final Context f15756a;
    public final int b;
    @DimenRes
    public final int c;
    public final VideoeditorMusicListItemBinding d;
    public final a e;
    public bbb<BaseMusicItem> f;
    public int g;
    public int h;
    public long i;
    public BaseMusicItem j;
    public AudioWaveView.b k;
    public final int l;

    /* loaded from: classes11.dex */
    public class a implements AudioWaveView.b {
        public a() {
        }

        @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView.b
        public final void C1(float f, long j) {
            MusicItemViewHolder musicItemViewHolder = MusicItemViewHolder.this;
            BaseMusicItem baseMusicItem = musicItemViewHolder.j;
            if (baseMusicItem != null) {
                MusicItemViewHolder.D(musicItemViewHolder, f, baseMusicItem);
            }
            AudioWaveView.b bVar = musicItemViewHolder.k;
            if (bVar != null) {
                bVar.C1(f, j);
            }
        }

        @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView.b
        public final void u0(float f) {
            MusicItemViewHolder musicItemViewHolder = MusicItemViewHolder.this;
            BaseMusicItem baseMusicItem = musicItemViewHolder.j;
            if (baseMusicItem != null) {
                MusicItemViewHolder.D(musicItemViewHolder, f, baseMusicItem);
            }
        }
    }

    public MusicItemViewHolder(@NonNull View view, int i) {
        super(view);
        View findChildViewById;
        View findChildViewById2;
        int i2;
        View view2 = this.itemView;
        int i3 = R$id.layout_try_music;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view2, i3);
        if (relativeLayout != null) {
            i3 = R$id.layout_wave;
            if (((RelativeLayout) ViewBindings.findChildViewById(view2, i3)) != null) {
                i3 = R$id.music_download_img;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view2, i3);
                if (imageView != null) {
                    i3 = R$id.music_download_progress;
                    RoundProgressView roundProgressView = (RoundProgressView) ViewBindings.findChildViewById(view2, i3);
                    if (roundProgressView != null) {
                        i3 = R$id.music_duration;
                        SuitableTextView suitableTextView = (SuitableTextView) ViewBindings.findChildViewById(view2, i3);
                        if (suitableTextView != null) {
                            i3 = R$id.music_info;
                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view2, i3);
                            if (relativeLayout2 != null) {
                                i3 = R$id.music_message;
                                if (((LinearLayout) ViewBindings.findChildViewById(view2, i3)) != null) {
                                    i3 = R$id.music_more;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view2, i3);
                                    if (imageView2 != null) {
                                        i3 = R$id.music_name;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view2, i3);
                                        if (textView != null) {
                                            i3 = R$id.music_play_status_img;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view2, i3);
                                            if (imageView3 != null) {
                                                i3 = R$id.music_poster;
                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view2, i3);
                                                if (imageView4 != null) {
                                                    i3 = R$id.music_poster_layout;
                                                    RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view2, i3);
                                                    if (relativeLayout3 != null) {
                                                        i3 = R$id.music_use_btn;
                                                        COUIButton cOUIButton = (COUIButton) ViewBindings.findChildViewById(view2, i3);
                                                        if (cOUIButton != null) {
                                                            i3 = R$id.tv_progress;
                                                            COUITextView cOUITextView = (COUITextView) ViewBindings.findChildViewById(view2, i3);
                                                            if (!(cOUITextView == null || (findChildViewById = ViewBindings.findChildViewById(view2, (i3 = R$id.v_line))) == null || (findChildViewById2 = ViewBindings.findChildViewById(view2, (i3 = R$id.v_mask))) == null)) {
                                                                i3 = R$id.wave_view;
                                                                AudioWaveView audioWaveView = (AudioWaveView) ViewBindings.findChildViewById(view2, i3);
                                                                if (audioWaveView != null) {
                                                                    this.d = new VideoeditorMusicListItemBinding((RelativeLayout) view2, relativeLayout, imageView, roundProgressView, suitableTextView, relativeLayout2, imageView2, textView, imageView3, imageView4, relativeLayout3, cOUIButton, cOUITextView, findChildViewById, findChildViewById2, audioWaveView);
                                                                    this.e = new a();
                                                                    this.h = -1;
                                                                    this.i = 0;
                                                                    this.l = 0;
                                                                    relativeLayout2.setOnClickListener(this);
                                                                    cOUIButton.setOnClickListener(this);
                                                                    relativeLayout3.setOnClickListener(this);
                                                                    imageView2.setOnClickListener(this);
                                                                    Context context = view.getContext();
                                                                    this.f15756a = context;
                                                                    this.l = context.getResources().getDimensionPixelSize(R$dimen.videoeditor_music_cloud_list_icon_corner);
                                                                    this.b = i;
                                                                    if (-1003 == i) {
                                                                        i2 = R$dimen.videoeditor_music_name_text_size_cloud;
                                                                    } else {
                                                                        i2 = R$dimen.videoeditor_music_name_text_size_local;
                                                                    }
                                                                    this.c = i2;
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view2.getResources().getResourceName(i3)));
    }

    public static void D(MusicItemViewHolder musicItemViewHolder, float f, BaseMusicItem baseMusicItem) {
        musicItemViewHolder.getClass();
        int timeSecondLength = (int) (((float) baseMusicItem.getTimeSecondLength()) * f);
        COUITextView cOUITextView = musicItemViewHolder.d.l;
        int i = timeSecondLength % 60;
        int i2 = timeSecondLength / 60;
        int i3 = i2 % 60;
        int i4 = i2 / 60;
        StringBuilder sb = new StringBuilder();
        if (i4 != 0) {
            sb.append(E(i4));
            sb.append(EventType.EventAssociationExtra.JOINT);
        }
        sb.append(E(i3));
        sb.append(EventType.EventAssociationExtra.JOINT);
        sb.append(E(i));
        cOUITextView.setText(sb.toString());
    }

    public static String E(int i) {
        if (i < 10) {
            return bic.a("0", i);
        }
        return String.valueOf(i);
    }

    public final void F(int i, View view) {
        BaseMusicItem baseMusicItem;
        bbb<BaseMusicItem> bbb = this.f;
        if (bbb != null && (baseMusicItem = this.j) != null) {
            bbb.x(view, this.g, baseMusicItem, i);
        }
    }

    public final void G(boolean z) {
        VideoeditorMusicListItemBinding videoeditorMusicListItemBinding = this.d;
        if (z) {
            BaseMusicItem baseMusicItem = this.j;
            if (baseMusicItem == null || !baseMusicItem.isDownloaded()) {
                videoeditorMusicListItemBinding.m.setVisibility(8);
                kg8.b("MusicItemViewHolder", 3, "[setPlayStatusVisible] not downloade");
                return;
            }
            videoeditorMusicListItemBinding.k.setVisibility(0);
            videoeditorMusicListItemBinding.m.setVisibility(0);
            return;
        }
        videoeditorMusicListItemBinding.k.setVisibility(8);
    }

    public final void H(boolean z) {
        VideoeditorMusicListItemBinding videoeditorMusicListItemBinding = this.d;
        if (z) {
            videoeditorMusicListItemBinding.i.setVisibility(0);
        } else {
            videoeditorMusicListItemBinding.i.setVisibility(8);
        }
    }

    public final void I(boolean z) {
        int i;
        u4c.a("[setWaveLayoutVisible] show=", z, "MusicItemViewHolder", 3);
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        this.d.o.setVisibility(i);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (e8k.h(400)) {
            kg8.j(3, "MusicItemViewHolder", "[onClick] fastDoubleClick");
        } else if (view.getId() == R$id.music_info) {
            F(0, view);
        } else if (view.getId() == R$id.music_poster_layout) {
            F(1, view);
        } else if (view.getId() == R$id.music_more) {
            F(4, view);
        } else if (view.getId() == R$id.music_use_btn) {
            VideoEditorTrackerHelper.b("201", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
            F(2, view);
        }
    }
}
