package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.util.Size;
import androidx.annotation.WorkerThread;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PhotoPageOpenAbilityCaller.kt */
@SourceDebugExtension({"SMAP\nPhotoPageOpenAbilityCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageOpenAbilityCaller.kt\ncom/oplus/gallery/business/open/PhotoPageOpenAbilityCaller\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,381:1\n1#2:382\n*E\n"})
/* loaded from: classes8.dex */
public final class alg {

    /* compiled from: PhotoPageOpenAbilityCaller.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $autoExecFunc;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$autoExecFunc = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[enterAIEliminate] autoExecType=" + this.$autoExecFunc;
        }
    }

    /* compiled from: PhotoPageOpenAbilityCaller.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[enterAIGCFunctionPage] IS_AGREE_AI_UNIT_PRIVACY config has updated.";
        }
    }

    /* compiled from: PhotoPageOpenAbilityCaller.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $itemID;
        final /* synthetic */ Bundle $params;
        final /* synthetic */ PhotoViewModel $photoVM;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoViewModel photoViewModel, int i, Bundle bundle) {
            super(0);
            this.$photoVM = photoViewModel;
            this.$itemID = i;
            this.$params = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$photoVM.L().u(this.$itemID, this.$params, false);
        }
    }

    /* compiled from: PhotoPageOpenAbilityCaller.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $params;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Bundle bundle) {
            super(0);
            this.$params = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[enterAIGCFunctionPage] 000 call successfully. bundle=" + this.$params;
        }
    }

    /* compiled from: PhotoPageOpenAbilityCaller.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $itemIDIfActionRequired;
        final /* synthetic */ Bundle $newParams;
        final /* synthetic */ PhotoViewModel $photoVM;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoViewModel photoViewModel, int i, Bundle bundle) {
            super(0);
            this.$photoVM = photoViewModel;
            this.$itemIDIfActionRequired = i;
            this.$newParams = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$photoVM.L().u(this.$itemIDIfActionRequired, this.$newParams, false);
        }
    }

    /* compiled from: PhotoPageOpenAbilityCaller.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $newParams;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Bundle bundle) {
            super(0);
            this.$newParams = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[enterAIGCFunctionPage] 206 jump to plug-download-checking page. bundle=" + this.$newParams;
        }
    }

    /* compiled from: PhotoPageOpenAbilityCaller.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $checkRes;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i) {
            super(0);
            this.$checkRes = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return kj1.a(new StringBuilder("[enterAIGCFunctionPage] enter failed. code="), this.$checkRes, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* compiled from: PhotoPageOpenAbilityCaller.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[enterBestTake] open best take function...";
        }
    }

    /* compiled from: PhotoPageOpenAbilityCaller.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ String $autoExecFunc;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(0);
            this.$autoExecFunc = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[enterGroupPhotoPage] autoExecType=" + this.$autoExecFunc;
        }
    }

    /* compiled from: PhotoPageOpenAbilityCaller.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isMimeSupported] mimeCheck result: " + this.$it;
        }
    }

    @WorkerThread
    public static Bundle a(PhotoViewModel photoViewModel, String str) {
        kg8.c("PhotoPageOpenAbilityCaller", 3, new a(str));
        oa oaVar = new oa(e(photoViewModel), str, f(photoViewModel));
        if (Intrinsics.areEqual(str, "openAIGCEliminate")) {
            return b(photoViewModel, R$id.action_ai_eliminate, R$id.action_edit, oaVar, null, 1);
        }
        return b(photoViewModel, R$id.action_passerby_eliminate, R$id.action_edit, oaVar, null, 1);
    }

    public static Bundle b(PhotoViewModel photoViewModel, int i2, int i3, lc lcVar, Bundle bundle, int i4) {
        int i5;
        lc.i("is_agree_ai_unit_privacy");
        kg8.c("PhotoPageOpenAbilityCaller", 3, b.INSTANCE);
        Intrinsics.checkNotNullParameter(photoViewModel, "photoVM");
        if (!lcVar.c()) {
            i5 = 201;
        } else if (!lcVar.b()) {
            i5 = 202;
        } else if (!lcVar.a()) {
            i5 = EventType.SCENE_MODE_AUDIO_IN;
        } else if (!lcVar.d(photoViewModel)) {
            i5 = EventType.SCENE_MODE_CAMERA;
        } else if (!lcVar.f()) {
            i5 = EventType.SCENE_MODE_VIDEO;
        } else if (lcVar.e()) {
            i5 = 206;
        } else {
            i5 = 0;
        }
        if (i5 == 0) {
            fw4.b(y41.f12395a, new c(photoViewModel, i2, bundle));
            kg8.c("PhotoPageOpenAbilityCaller", 3, new d(bundle));
            Bundle bundle2 = new Bundle();
            bundle2.putInt("apiproxy_biz_code", 0);
            return bundle2;
        } else if (i5 != 206) {
            kg8.H("PhotoPageOpenAbilityCaller", 3, new g(i5));
            Bundle bundle3 = new Bundle();
            bundle3.putInt("apiproxy_biz_code", i5);
            return bundle3;
        } else {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("open_ability_base_editor", i4);
            fw4.b(y41.f12395a, new e(photoViewModel, i3, bundle));
            kg8.c("PhotoPageOpenAbilityCaller", 3, new f(bundle));
            Bundle bundle4 = new Bundle();
            bundle4.putInt("apiproxy_biz_code", EventType.SCENE_MODE_DOWNLOAD);
            return bundle4;
        }
    }

    @WorkerThread
    public static Bundle c(PhotoViewModel photoViewModel) {
        kg8.i("PhotoPageOpenAbilityCaller", h.INSTANCE, 2);
        return b(photoViewModel, R$id.action_ai_best_take, R$id.action_edit, new r1(e(photoViewModel), f(photoViewModel)), null, 9);
    }

    @WorkerThread
    public static Bundle d(PhotoViewModel photoViewModel, String str) {
        Bundle bundle;
        kg8.c("PhotoPageOpenAbilityCaller", 3, new i(str));
        hc9 hc9 = new hc9(photoViewModel, str);
        if (str != null) {
            bundle = yn.a("open_ability_group_photo", str);
        } else {
            bundle = null;
        }
        int i2 = R$id.action_group_photo;
        return b(photoViewModel, i2, i2, hc9, bundle, 0);
    }

    public static Size e(PhotoViewModel photoViewModel) {
        PhotoItemViewData f2 = e7j.f(photoViewModel.H());
        if (f2 != null) {
            return new Size(f2.g(), f2.c());
        }
        return new Size(0, 0);
    }

    public static boolean f(PhotoViewModel photoViewModel) {
        PhotoItemViewData f2 = e7j.f(photoViewModel.H());
        boolean z = false;
        if (f2 != null) {
            if (f2.k() && !exf.b(f2)) {
                z = true;
            }
            kg8.c("PhotoPageOpenAbilityCaller", 3, new j(z));
        }
        return z;
    }
}
