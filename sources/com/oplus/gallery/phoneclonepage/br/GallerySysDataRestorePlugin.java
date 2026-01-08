package com.oplus.gallery.phoneclonepage.br;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.aj1;
import com.oplus.aiunit.vision.cj1;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.gn1;
import com.oplus.aiunit.vision.i4a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.zi1;
import com.oplus.backup.sdk.common.host.BREngineConfig;
import com.oplus.backup.sdk.component.BRPluginHandler;
import com.oplus.backup.sdk.component.plugin.RestorePlugin;
import com.oplus.backup.sdk.host.listener.ProgressHelper;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GallerySysDataRestorePlugin.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 /2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J&\u0010\u000f\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0012\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0013\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0014\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0015\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0016\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0017\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016R\u0016\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010\u0019¨\u00061"}, d2 = {"Lcom/oplus/gallery/phoneclonepage/br/GallerySysDataRestorePlugin;", "Lcom/oplus/backup/sdk/component/plugin/RestorePlugin;", "", "initBRInfo", "", "componentCompleteCount", "Landroid/os/Bundle;", "progressBundle", "freshIfNeed", "Landroid/content/Context;", "context", "Lcom/oplus/backup/sdk/component/BRPluginHandler;", "brPluginHandler", "Lcom/oplus/backup/sdk/common/host/BREngineConfig;", "config", "onCreate", "bundle", "onPreview", "onPrepare", "onRestore", "onPause", "onContinue", "onCancel", "onDestroy", "maxCount", "I", "completeCount", "Lcom/oplus/aiunit/vision/i4a;", "currentComponent", "Lcom/oplus/aiunit/vision/i4a;", "brEngineConfig", "Lcom/oplus/backup/sdk/common/host/BREngineConfig;", "bRPluginHandler", "Lcom/oplus/backup/sdk/component/BRPluginHandler;", "", "isCancel", "Z", "", "Lcom/oplus/aiunit/vision/gn1;", "components", "[Lcom/oplus/aiunit/vision/gn1;", "", "lastUpdateTime", "J", "errorCode", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "phoneclonepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GallerySysDataRestorePlugin extends RestorePlugin {
    public static final a Companion = new a();
    public static final String TAG = "GallerySysDataRestorePlugin";
    private BRPluginHandler bRPluginHandler;
    private BREngineConfig brEngineConfig;
    private int completeCount;
    private final gn1[] components = zi1.f();
    private i4a currentComponent;
    private int errorCode;
    private boolean isCancel;
    private long lastUpdateTime;
    private int maxCount;

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $componentCompleteCount;
        final /* synthetic */ GallerySysDataRestorePlugin this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, GallerySysDataRestorePlugin gallerySysDataRestorePlugin) {
            super(0);
            this.$componentCompleteCount = i;
            this.this$0 = gallerySysDataRestorePlugin;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onRestore, updateProgress, componentCount=" + this.$componentCompleteCount + " allCount=" + (this.this$0.completeCount + this.$componentCompleteCount);
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ aj1 $brInfo;
        final /* synthetic */ gn1 $component;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(gn1 gn1, aj1 aj1) {
            super(0);
            this.$component = gn1;
            this.$brInfo = aj1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initBRInfo, component = " + this.$component + ", brInfo=" + this.$brInfo;
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ GallerySysDataRestorePlugin this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(GallerySysDataRestorePlugin gallerySysDataRestorePlugin, long j) {
            super(0);
            this.this$0 = gallerySysDataRestorePlugin;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("initBRInfo, maxCount = ");
            sb.append(this.this$0.maxCount);
            sb.append(", costTime = ");
            return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCancel";
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCreate";
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroy";
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $resultBundle;
        final /* synthetic */ GallerySysDataRestorePlugin $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Bundle bundle, GallerySysDataRestorePlugin gallerySysDataRestorePlugin) {
            super(0);
            this.$resultBundle = bundle;
            this.$this_runCatching = gallerySysDataRestorePlugin;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDestroy] resultBundle: " + this.$resultBundle + " maxCount: " + this.$this_runCatching.maxCount + " completeCount: " + this.$this_runCatching.completeCount;
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroy, error: " + this.$it;
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPrepare";
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPreview";
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onRestore";
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Bundle $progressBundle;
        final /* synthetic */ GallerySysDataRestorePlugin $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(GallerySysDataRestorePlugin gallerySysDataRestorePlugin, Bundle bundle) {
            super(1);
            this.$this_runCatching = gallerySysDataRestorePlugin;
            this.$progressBundle = bundle;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.$this_runCatching.freshIfNeed(i, this.$progressBundle);
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ gn1 $component;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(gn1 gn1, long j) {
            super(0);
            this.$component = gn1;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onRestore, component=");
            sb.append(this.$component);
            sb.append(", costTime=");
            return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
        }
    }

    /* compiled from: GallerySysDataRestorePlugin.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onRestore] error: " + this.$it;
        }
    }

    /* access modifiers changed from: private */
    public final void freshIfNeed(int i2, Bundle bundle) {
        if (System.currentTimeMillis() - this.lastUpdateTime > SDKConfig.CWR_TIME) {
            kg8.i(TAG, new b(i2, this), 2);
            ProgressHelper.putCompletedCount(bundle, this.completeCount + i2);
            BRPluginHandler bRPluginHandler = this.bRPluginHandler;
            if (bRPluginHandler != null) {
                bRPluginHandler.updateProgress(bundle);
            }
            this.lastUpdateTime = System.currentTimeMillis();
        }
    }

    private final void initBRInfo() {
        String str;
        boolean z;
        BREngineConfig bREngineConfig = this.brEngineConfig;
        if (bREngineConfig != null) {
            str = bREngineConfig.getRestoreRootPath();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.K(TAG, "initBRInfo, restoreRootPath is null!", null);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        gn1[] gn1Arr = this.components;
        int i2 = 0;
        for (gn1 gn1 : gn1Arr) {
            aj1 c2 = gn1.c(this, str);
            kg8.i(TAG, new c(gn1, c2), 2);
            i2 += c2.b;
        }
        this.maxCount = i2;
        kg8.i(TAG, new d(this, currentTimeMillis), 2);
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onCancel(Bundle bundle) {
        kg8.i(TAG, e.INSTANCE, 2);
        this.isCancel = true;
        i4a i4a = this.currentComponent;
        if (i4a != null) {
            i4a.onCancel();
        }
    }

    @Override // com.oplus.backup.sdk.component.plugin.AbstractPlugin
    public void onCreate(Context context, BRPluginHandler bRPluginHandler, BREngineConfig bREngineConfig) {
        super.onCreate(context, bRPluginHandler, bREngineConfig);
        kg8.i(TAG, f.INSTANCE, 2);
        this.completeCount = 0;
        this.brEngineConfig = bREngineConfig;
        this.bRPluginHandler = bRPluginHandler;
        this.isCancel = false;
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public Bundle onDestroy(Bundle bundle) {
        Object obj;
        kg8.i(TAG, g.INSTANCE, 2);
        Bundle bundle2 = new Bundle();
        try {
            Result.Companion companion = Result.Companion;
            int b2 = cj1.b(this.maxCount, this.completeCount, this.errorCode, this.isCancel);
            if (b2 == 2) {
                bundle2.putInt(ProgressHelper.BR_ERROR_CODE, -this.errorCode);
                bundle2.putString(ProgressHelper.BR_ERROR_MSG, "");
            }
            ProgressHelper.putBRResult(bundle2, b2);
            ProgressHelper.putMaxCount(bundle2, this.maxCount);
            ProgressHelper.putCompletedCount(bundle2, this.completeCount);
            kg8.i(TAG, new h(bundle2, this), 2);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.u(TAG, null, new i(r6), 2);
        }
        return bundle2;
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public Bundle onPrepare(Bundle bundle) {
        kg8.i(TAG, j.INSTANCE, 2);
        initBRInfo();
        Bundle bundle2 = new Bundle();
        ProgressHelper.putMaxCount(bundle2, this.maxCount);
        return bundle2;
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public Bundle onPreview(Bundle bundle) {
        kg8.i(TAG, k.INSTANCE, 2);
        return new Bundle();
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onRestore(Bundle bundle) {
        String str;
        String str2;
        boolean z;
        Object obj;
        int i2;
        aj1 c2;
        kg8.i(TAG, l.INSTANCE, 2);
        BREngineConfig bREngineConfig = this.brEngineConfig;
        if (bREngineConfig != null) {
            str = bREngineConfig.getRestoreRootPath();
        } else {
            str = null;
        }
        BREngineConfig bREngineConfig2 = this.brEngineConfig;
        if (bREngineConfig2 != null) {
            str2 = bREngineConfig2.getSource();
        } else {
            str2 = null;
        }
        if (str == null) {
            kg8.K(TAG, "[onRestore] rootPath is null!", null);
            return;
        }
        Bundle bundle2 = new Bundle();
        if (Intrinsics.areEqual(str2, GallerySysDataBRPluginService.BACKUP_SOURCE_TYPE_BACKUP_RESTORE)) {
            z = true;
        } else {
            z = Intrinsics.areEqual(str2, GallerySysDataBRPluginService.BACKUP_SOURCE_TYPE_PHONE_CLONE);
        }
        if (z) {
            try {
                Result.Companion companion = Result.Companion;
                gn1[] gn1Arr = this.components;
                for (gn1 gn1 : gn1Arr) {
                    if (this.isCancel) {
                        break;
                    }
                    this.currentComponent = gn1;
                    m mVar = new m(this, bundle2);
                    gn1.getClass();
                    Intrinsics.checkNotNullParameter(mVar, TrackHelper.KEY_ACTION_NAME);
                    gn1.f4660a = mVar;
                    long currentTimeMillis = System.currentTimeMillis();
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String b2 = gn1.b(context, this, str);
                    kg8.i(TAG, new n(gn1, currentTimeMillis), 2);
                    i4a i4a = this.currentComponent;
                    if (i4a == null || (c2 = i4a.c(this, str)) == null) {
                        i2 = 1;
                    } else {
                        i2 = c2.b;
                    }
                    if (Intrinsics.areEqual("success", b2)) {
                        this.completeCount += i2;
                    } else {
                        i4a i4a2 = this.currentComponent;
                        Intrinsics.checkNotNull(i4a2, "null cannot be cast to non-null type com.oplus.gallery.phoneclonepage.br.BaseBRComponent");
                        this.errorCode = cj1.d((gn1) i4a2, this.errorCode);
                    }
                    kg8.b(TAG, 3, "onRestore, expectCount = " + i2 + ", completeCount = " + this.completeCount + ", maxCount = " + this.maxCount);
                    ProgressHelper.putMaxCount(bundle2, this.maxCount);
                    ProgressHelper.putCompletedCount(bundle2, this.completeCount);
                    BRPluginHandler bRPluginHandler = this.bRPluginHandler;
                    if (bRPluginHandler != null) {
                        bRPluginHandler.updateProgress(bundle2);
                    }
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r13 = Result.m102exceptionOrNullimpl(obj);
            if (r13 != null) {
                kg8.u(TAG, null, new o(r13), 2);
                return;
            }
            return;
        }
        kg8.e(TAG, "onRestore not BackupRestore or PhoneClone", null);
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onContinue(Bundle bundle) {
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onPause(Bundle bundle) {
    }
}
