package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.lifecycle.LifecycleOwnerKt;
import com.baidu.platform.comapi.map.MapController;
import com.meicam.sdk.NvsCaptureSceneInfo;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.lxb;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.prj;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qrj;
import com.oplus.aiunit.vision.rrj;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.srj;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.trj;
import com.oplus.aiunit.vision.urj;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.yuj;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.albumsetpage.R$anim;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.business_lib.R$id;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.videoedit.EditVideoData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: SelectionActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "Lcom/oplus/aiunit/vision/hbe;", "Lcom/oplus/aiunit/vision/fue;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectionActivity extends BasePermissionsActivity implements hbe<fue> {
    public static final /* synthetic */ int H = 0;
    public SelectInputData D;
    public PanelDialog E;
    public final sue C = new sue();
    public final Lazy F = LazyKt.lazy(new c(this));
    public final Lazy G = LazyKt.lazy(new b(this));

    /* compiled from: SelectionActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity$dealSave$1", f = "SelectionActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function1<Continuation<? super Set<? extends fue>>, Object> {
        final /* synthetic */ Set<fue> $selectedItems;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Set<fue> set, Continuation<? super a> continuation) {
            super(1, continuation);
            this.$selectedItems = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.$selectedItems, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Set<? extends fue>> continuation) {
            return invoke((Continuation<? super Set<fue>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return this.$selectedItems;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(Continuation<? super Set<fue>> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SelectionActivity.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SelectionActivity selectionActivity) {
            super(0);
            this.this$0 = selectionActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(p7b.b("finish_VideoWallPaperCut", false, this.this$0.getIntent()));
        }
    }

    /* compiled from: SelectionActivity.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SelectionActivity selectionActivity) {
            super(0);
            this.this$0 = selectionActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(p7b.b("isVideoWallPaperCut", false, this.this$0.getIntent()));
        }
    }

    public static final void r0(SelectionActivity selectionActivity, List list) {
        SelectInputData selectInputData = selectionActivity.D;
        if (selectInputData != null) {
            Intrinsics.checkNotNullParameter(selectInputData, "selectInputData");
            Intrinsics.checkNotNullParameter("0", "operateResult");
            Intrinsics.checkNotNullParameter(list, "items");
            ynm.c(kom.b, "2006019001", "2006019", null, false, new yuj(selectionActivity, selectInputData, list, "0", null, null), 12);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        if (!isFinishing()) {
            super.finish();
            overridePendingTransition(R$anim.selection_activity_close_enter_anim, R$anim.selection_activity_close_exit_anim);
            kg8.e("SelectionActivity", "finish", null);
            y(0);
        }
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0200, code lost:
        if (r0.equals(com.videoeditor.requestconverter.utils.VideoUtils.IMAGE_UNSPECIFIED) == false) goto L_0x022f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0207, code lost:
        if (r0.equals(com.videoeditor.requestconverter.utils.VideoUtils.VIDEO_UNSPECIFIED) == false) goto L_0x022f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0211, code lost:
        if (r0.equals("vnd.android.cursor.dir/video") == false) goto L_0x022f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0214, code lost:
        getIntent().setType(com.videoeditor.requestconverter.utils.VideoUtils.VIDEO_UNSPECIFIED);
        r27 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0225, code lost:
        if (r0.equals("vnd.android.cursor.dir/image") != false) goto L_0x0227;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0227, code lost:
        getIntent().setType(com.videoeditor.requestconverter.utils.VideoUtils.IMAGE_UNSPECIFIED);
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x016c  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0170  */
    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o0(boolean r59) {
        /*
        // Method dump skipped, instructions count: 736
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity.o0(boolean):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 255 && i2 == -1) {
            if (((Boolean) this.G.getValue()).booleanValue()) {
                setResult(-1, intent);
            }
            s0();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        SelectInputData selectInputData;
        if (bundle != null) {
            selectInputData = (SelectInputData) bundle.getParcelable("selectInputData.saveKey");
        } else {
            selectInputData = null;
        }
        this.D = selectInputData;
        super.onCreate(bundle);
        f0();
        overridePendingTransition(R$anim.selection_activity_open_enter_anim, R$anim.selection_activity_open_exit_anim);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.C.j();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (j() > 1) {
            return false;
        }
        int itemId = menuItem.getItemId();
        if (itemId == R$id.cancel) {
            setResult(0);
            s0();
            return true;
        } else if (itemId != com.oplus.gallery.basebiz.R$id.save) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            u0();
            return true;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("selectInputData.saveKey", this.D);
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemsChange(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
    }

    @Override // com.oplus.aiunit.vision.fbe
    public final void onSelectionChange(Object obj, NotifyState notifyState) {
        fue fue = (fue) obj;
        Intrinsics.checkNotNullParameter(notifyState, "state");
        SelectInputData selectInputData = this.D;
        if (selectInputData != null && !selectInputData.getSelectMulti() && sla.a.b(this.C, 0, false, 3) > 0) {
            u0();
        }
    }

    public final void s0() {
        PanelDialog panelDialog = this.E;
        if (panelDialog != null) {
            panelDialog.dismiss();
        }
    }

    public final Bundle t0() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isVideoWallPaperCut", ((Boolean) this.F.getValue()).booleanValue());
        bundle.putBoolean("finish_VideoWallPaperCut", ((Boolean) this.G.getValue()).booleanValue());
        bundle.putLong("video-trim-min-duration", p7b.e(getIntent(), "video-trim-min-duration", 0));
        bundle.putLong("video-trim-max-duration", p7b.e(getIntent(), "video-trim-max-duration", Long.MAX_VALUE));
        bundle.putInt("video-trim-target-max-width", p7b.d(Integer.MIN_VALUE, getIntent(), "video-trim-target-max-width"));
        bundle.putInt("video-trim-target-max-height", p7b.d(Integer.MIN_VALUE, getIntent(), "video-trim-target-max-height"));
        bundle.putInt("video-trim-target-max-side", p7b.d(Integer.MIN_VALUE, getIntent(), "video-trim-target-max-side"));
        bundle.putInt("video-trim-target-max-frame-rate", p7b.d(30, getIntent(), "video-trim-target-max-frame-rate"));
        bundle.putInt("video-trim-target-max-bit-rate", p7b.d(20000000, getIntent(), "video-trim-target-max-bit-rate"));
        bundle.putString("video-trim-target-container-format", p7b.g(getIntent(), "video-trim-target-container-format"));
        bundle.putString("video-trim-target-codec-format", p7b.g(getIntent(), "video-trim-target-codec-format"));
        bundle.putBoolean("video-trim-keep-hdr", p7b.b("video-trim-keep-hdr", true, getIntent()));
        bundle.putInt("video-trim-max-support-bit", p7b.d(Integer.MAX_VALUE, getIntent(), "video-trim-max-support-bit"));
        return bundle;
    }

    public final void u0() {
        sue sue = this.C;
        boolean z = false;
        Set<fue> p = sue.p(false);
        kg8.e("SelectionActivity", "onOptionsItemSelected click save: " + p, null);
        if (p.isEmpty()) {
            kg8.o("SelectionActivity", "onOptionsItemSelected: select none, but click save !", null);
            setResult(0);
            s0();
        } else {
            kg8.e("SelectionActivity", "dealSave action is " + getIntent().getAction(), null);
            String action = getIntent().getAction();
            if (Intrinsics.areEqual(action, "android.intent.action.PICK")) {
                String g = p7b.g(getIntent(), NvsCaptureSceneInfo.CAPTURESCENE_INFO_IMAGE_FILLMODE_CROP);
                if (g == null || g.length() == 0) {
                    z = true;
                }
                if (!z) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new trj(p, this, null), 3, null);
                } else {
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new qrj(this, p, null), 3, null);
                }
            } else if (Intrinsics.areEqual(action, "android.intent.action.GET_CONTENT")) {
                SelectInputData selectInputData = this.D;
                if (selectInputData != null) {
                    Job unused3 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new prj(this, selectInputData, p, null), 3, null);
                }
            } else if (ArraysKt.contains((String[]) y11.a.C.getValue(), action)) {
                Job unused4 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new urj(p, this, null), 3, null);
            } else if (ArraysKt.contains((String[]) y11.a.E.getValue(), action)) {
                Job unused5 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new srj(p, this, null), 3, null);
            } else if (Intrinsics.areEqual(action, (String) y11.a.B.getValue())) {
                Job unused6 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new rrj(this, p, null), 3, null);
            } else {
                kg8.K("SelectionActivity", "dealSave: " + getIntent().getAction() + " have other conditions.", null);
            }
        }
        sue.A(new a(p, null));
    }

    public final boolean v0(String str) {
        boolean z;
        qlc qlc;
        boolean z2 = false;
        if (str == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        fue b2 = fue.b(str);
        Intrinsics.checkNotNull(b2);
        if (j45.j(b2) == 3) {
            z = true;
        } else {
            z = false;
        }
        if (((Boolean) this.F.getValue()).booleanValue() && z) {
            z2 = true;
        }
        if (z2) {
            Uri d2 = j45.d(b2);
            MediaObject g = j45.g(b2);
            if (g instanceof qlc) {
                qlc = (qlc) g;
            } else {
                qlc = null;
            }
            new a7l.a((Object) this, t0(), new pkh("router://videoeditor/video_editor_intro_activity"), (Integer) 255, (Bundle) null, false, false, (Function1) new d(this, d2, qlc, currentTimeMillis), (int) PsExtractor.VIDEO_STREAM_MASK).a();
        }
        return z2;
    }

    /* compiled from: SelectionActivity.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Intent, Unit> {
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ Uri $mediaUri;
        final /* synthetic */ long $startTimeMillis;
        final /* synthetic */ SelectionActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionActivity selectionActivity, Uri uri, qlc qlc, long j) {
            super(1);
            this.this$0 = selectionActivity;
            this.$mediaUri = uri;
            this.$mediaItem = qlc;
            this.$startTimeMillis = j;
        }

        public final void invoke(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            SelectionActivity selectionActivity = this.this$0;
            Uri uri = this.$mediaUri;
            qlc qlc = this.$mediaItem;
            long j = this.$startTimeMillis;
            intent.setAction((String) y11.a.u.getValue());
            intent.setPackage(selectionActivity.getPackageName());
            intent.setDataAndType(uri, VideoUtils.VIDEO_UNSPECIFIED);
            intent.putExtra("invoker", "wallpaper");
            if (qlc != null) {
                String valueOf = String.valueOf(uri);
                int s = qlc.s();
                int R = qlc.R();
                int y = qlc.y();
                int h = vlc.h(qlc);
                long x = qlc.x();
                lxb A = vlc.A(qlc);
                intent.putExtra("edit_video_data", new EditVideoData(valueOf, s, R, y, h, 0, x, A != null ? A.F : null, qlc.K(), qlc.H()));
            }
            intent.putExtra("start_time_millis", j);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
            invoke(intent);
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i, boolean z) {
    }
}
