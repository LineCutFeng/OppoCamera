package com.oplus.gallery.videoeditorpage.video.business.music.source;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.Point;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.coui.appcompat.textview.COUITextView;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.oplus.aiunit.vision.a21;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.rgj;
import com.oplus.aiunit.vision.yfj;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$style;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicLibraryFragmentBinding;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.music.BaseMusicFragment;
import com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment;
import com.oplus.gallery.videoeditorpage.video.business.music.source.local.ImportMusicFragment;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SongLibraryDialog.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u00020\u00042\u00020\u0005:\u0003\b\t\nB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/music/source/SongLibraryDialog;", "Landroidx/fragment/app/DialogFragment;", "Lcom/oplus/gallery/videoeditorpage/video/business/music/BaseMusicFragment$b;", "Lcom/oplus/gallery/videoeditorpage/resource/room/entity/BaseMusicItem;", "Landroid/content/DialogInterface$OnKeyListener;", "Lcom/coui/appcompat/segmentbutton/COUISegmentButtonLayout$SegmentButtonDrawDelegate;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "c", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class SongLibraryDialog extends DialogFragment implements BaseMusicFragment.b<BaseMusicItem>, DialogInterface.OnKeyListener, COUISegmentButtonLayout.SegmentButtonDrawDelegate {
    public static final /* synthetic */ int m = 0;
    public ch6 e;
    public c g;
    public int h;
    public VideoeditorMusicLibraryFragmentBinding i;
    public a l;
    public final Lazy d = LazyKt.lazy(new f(this));
    public List<? extends Fragment> f = CollectionsKt.emptyList();
    public final Lazy j = LazyKt.lazy(new e(this));
    public final Lazy k = LazyKt.lazy(new d(this));

    /* compiled from: SongLibraryDialog.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void a(BaseMusicItem baseMusicItem);

        void b(String str);

        void c(boolean z, BaseMusicItem baseMusicItem, int i, String str);
    }

    /* compiled from: SongLibraryDialog.kt */
    /* loaded from: classes11.dex */
    public interface b {
        void onChange();
    }

    /* compiled from: SongLibraryDialog.kt */
    /* loaded from: classes11.dex */
    public final class c extends FragmentPagerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SongLibraryDialog f15753a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SongLibraryDialog songLibraryDialog, FragmentManager fragmentManager) {
            super(fragmentManager, 1);
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            this.f15753a = songLibraryDialog;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final int getCount() {
            return this.f15753a.f.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public final Fragment getItem(int i) {
            return (Fragment) this.f15753a.f.get(i);
        }
    }

    /* compiled from: SongLibraryDialog.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ SongLibraryDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SongLibraryDialog songLibraryDialog) {
            super(0);
            this.this$0 = songLibraryDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.videoeditor_cancel_action_large_screen_width));
        }
    }

    /* compiled from: SongLibraryDialog.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ SongLibraryDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SongLibraryDialog songLibraryDialog) {
            super(0);
            this.this$0 = songLibraryDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.videoeditor_cancel_action_small_screen_width));
        }
    }

    /* compiled from: SongLibraryDialog.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<MaterialShapeDrawable> {
        final /* synthetic */ SongLibraryDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SongLibraryDialog songLibraryDialog) {
            super(0);
            this.this$0 = songLibraryDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MaterialShapeDrawable invoke() {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            Context context = this.this$0.getContext();
            if (context != null) {
                materialShapeDrawable.setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCornerSizes((float) context.getResources().getDimensionPixelSize(R$dimen.videoeditor_musicbeat_corner)).build());
                materialShapeDrawable.setFillColor(ColorStateList.valueOf(ContextCompat.getColor(context, R$color.color_1E1E1E)));
            }
            return materialShapeDrawable;
        }
    }

    public final void M1() {
        ViewGroup.LayoutParams layoutParams;
        COUITextView cOUITextView;
        Context context = getContext();
        if (context != null) {
            VideoeditorMusicLibraryFragmentBinding videoeditorMusicLibraryFragmentBinding = this.i;
            COUITextView cOUITextView2 = null;
            if (videoeditorMusicLibraryFragmentBinding == null || (cOUITextView = videoeditorMusicLibraryFragmentBinding.b) == null) {
                layoutParams = null;
            } else {
                layoutParams = cOUITextView.getLayoutParams();
            }
            if (yfj.v(context)) {
                if (layoutParams != null) {
                    layoutParams.width = ((Number) this.k.getValue()).intValue();
                }
            } else if (layoutParams != null) {
                layoutParams.width = ((Number) this.j.getValue()).intValue();
            }
            VideoeditorMusicLibraryFragmentBinding videoeditorMusicLibraryFragmentBinding2 = this.i;
            if (videoeditorMusicLibraryFragmentBinding2 != null) {
                cOUITextView2 = videoeditorMusicLibraryFragmentBinding2.b;
            }
            if (cOUITextView2 != null) {
                cOUITextView2.setLayoutParams(layoutParams);
            }
        }
    }

    public final void N1() {
        EditorActivity editorActivity;
        Window window;
        int i;
        int i2;
        FragmentActivity activity = getActivity();
        if (activity instanceof EditorActivity) {
            editorActivity = (EditorActivity) activity;
        } else {
            editorActivity = null;
        }
        if (editorActivity != null) {
            int intValue = editorActivity.k().e.f14056a.intValue();
            Point f2 = ogj.f(editorActivity);
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.getDecorView().setPadding(0, 0, 0, 0);
                boolean v = yfj.v(editorActivity);
                WindowManager.LayoutParams attributes = window.getAttributes();
                int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.videoeditor_song_list_lr_margin);
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.videoeditor_song_list_tb_margin);
                kg8.b("SongLibraryDialog", 3, "[initWindow] size = " + f2);
                int b2 = rgj.b(editorActivity);
                if (!v || intValue != 2) {
                    i = f2.y;
                } else {
                    i = f2.x;
                }
                int dimensionPixelSize3 = (i - getResources().getDimensionPixelSize(R$dimen.videoeditor_musiclib_top)) - b2;
                if (v) {
                    dimensionPixelSize3 = i - (dimensionPixelSize2 * 2);
                }
                if (v) {
                    window.setGravity(17);
                    attributes.dimAmount = 0.6f;
                    i2 = f2.x - (dimensionPixelSize * 2);
                } else {
                    attributes.dimAmount = 0.0f;
                    window.setGravity(80);
                    i2 = f2.x;
                }
                window.setLayout(i2, dimensionPixelSize3);
                attributes.flags |= 2;
                window.setAttributes(attributes);
                window.getDecorView().setBackgroundResource(R$color.transparent);
                window.setWindowAnimations(R$style.musicLibDialogAnimator);
                rgj.d(window);
            }
        }
    }

    public final void O1(boolean z, BaseMusicItem baseMusicItem, int i, String str) {
        boolean z2;
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            boolean z3 = true;
            if (activity == null || !activity.isFinishing()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                FragmentActivity activity2 = getActivity();
                if (activity2 == null || !activity2.isDestroyed()) {
                    z3 = false;
                }
                if (!z3) {
                    Intrinsics.checkNotNullParameter(this, "<this>");
                    if (isAdded()) {
                        dismissAllowingStateLoss();
                    }
                    if (this.e == null) {
                        kg8.l("SongLibraryDialog", 3, "editorEngine is null", null);
                        return;
                    }
                    a aVar = this.l;
                    if (aVar != null) {
                        aVar.c(z, baseMusicItem, i, str);
                        return;
                    }
                    return;
                }
            }
        }
        kg8.b("SongLibraryDialog", 3, "dismiss, activity is finish .");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.BaseMusicFragment.b
    public final void R(BaseMusicItem baseMusicItem, String str, int i) {
        Intrinsics.checkNotNullParameter(str, "sourceId");
        kg8.b("SongLibraryDialog", 3, "onSelected categoryId = " + i + ", sourceId = " + str + ", entity = " + baseMusicItem);
        O1(true, baseMusicItem, i, str);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.BaseMusicFragment.b
    public final void n0(BaseMusicItem baseMusicItem) {
        Intrinsics.checkNotNullParameter(baseMusicItem, "t");
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(baseMusicItem);
        }
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonDrawDelegate
    public final Boolean needProxy() {
        return Boolean.TRUE;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.BaseMusicFragment.b
    public final void o0(String str) {
        a aVar = this.l;
        if (aVar != null) {
            aVar.b(str);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        M1();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kg8.b("SongLibraryDialog", 3, "onCreate savedInstanceState:" + bundle);
        if (bundle != null) {
            O1(false, null, -1, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R$layout.videoeditor_music_library_fragment, viewGroup, false);
        int i = R$id.action_bar_cancel;
        COUITextView cOUITextView = (COUITextView) ViewBindings.findChildViewById(inflate, i);
        if (cOUITextView != null) {
            i = R$id.music_fragment_view_pager;
            ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(inflate, i);
            if (viewPager != null) {
                ConstraintLayout constraintLayout2 = (ConstraintLayout) inflate;
                int i2 = R$id.segment_buttons_small;
                COUISegmentButtonLayout cOUISegmentButtonLayout = (COUISegmentButtonLayout) ViewBindings.findChildViewById(inflate, i2);
                if (cOUISegmentButtonLayout != null) {
                    this.i = new VideoeditorMusicLibraryFragmentBinding(constraintLayout2, cOUITextView, viewPager, cOUISegmentButtonLayout);
                    Fragment[] fragmentArr = new Fragment[2];
                    CloudSongLibFragment cloudSongLibFragment = new CloudSongLibFragment();
                    ch6 ch6 = this.e;
                    cloudSongLibFragment.f = ch6;
                    if (ch6 != null) {
                        ch6.c(cloudSongLibFragment);
                    }
                    cloudSongLibFragment.h = "library";
                    cloudSongLibFragment.i = "music_lib";
                    cloudSongLibFragment.g = this;
                    Unit unit = Unit.INSTANCE;
                    fragmentArr[0] = cloudSongLibFragment;
                    ImportMusicFragment importMusicFragment = new ImportMusicFragment();
                    ch6 ch62 = this.e;
                    importMusicFragment.f = ch62;
                    if (ch62 != null) {
                        ch62.c(importMusicFragment);
                    }
                    importMusicFragment.h = "import";
                    importMusicFragment.i = "import_music";
                    importMusicFragment.g = this;
                    fragmentArr[1] = importMusicFragment;
                    this.f = CollectionsKt.listOf((Object[]) fragmentArr);
                    VideoeditorMusicLibraryFragmentBinding videoeditorMusicLibraryFragmentBinding = this.i;
                    if (!(videoeditorMusicLibraryFragmentBinding == null || (constraintLayout = videoeditorMusicLibraryFragmentBinding.f15640a) == null)) {
                        constraintLayout.post(new a21(this, 9));
                    }
                    VideoeditorMusicLibraryFragmentBinding videoeditorMusicLibraryFragmentBinding2 = this.i;
                    if (videoeditorMusicLibraryFragmentBinding2 != null) {
                        return videoeditorMusicLibraryFragmentBinding2.f15640a;
                    }
                    return null;
                }
                i = i2;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        Intrinsics.checkNotNullParameter(keyEvent, NotificationCompat.CATEGORY_EVENT);
        if (keyEvent.getAction() != 0 || i != 4) {
            return false;
        }
        O1(false, null, -1, null);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            dialog.setOnKeyListener(this);
        }
        N1();
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonDrawDelegate
    public final Paint setCustomBackrgoundPaint() {
        int i;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        Context context = getContext();
        if (context != null) {
            i = Integer.valueOf(ContextCompat.getColor(context, R$color.color_B2333333)).intValue();
        } else {
            i = -7829368;
        }
        paint.setColor(i);
        return paint;
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonDrawDelegate
    public final Paint setCustomIndicatorPaint() {
        int i;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            i = Integer.valueOf(e0m.b(context)).intValue();
        } else {
            i = ViewCompat.MEASURED_STATE_MASK;
        }
        paint.setColor(i);
        paint.setBlendMode(BlendMode.SCREEN);
        return paint;
    }
}
