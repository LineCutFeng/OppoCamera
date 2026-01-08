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
import com.oplus.backup.sdk.component.plugin.BackupPlugin;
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

/* compiled from: GallerySysDataBackupPlugin.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 02\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b.\u0010/J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J&\u0010\u000f\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u0013\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u0014\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u0015\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u0016\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u0017\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001cR\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010\u0019¨\u00062"}, d2 = {"Lcom/oplus/gallery/phoneclonepage/br/GallerySysDataBackupPlugin;", "Lcom/oplus/backup/sdk/component/plugin/BackupPlugin;", "", "initBRInfo", "Landroid/os/Bundle;", "progressBundle", "", "componentCompleteCount", "freshIfNeed", "Landroid/content/Context;", "context", "Lcom/oplus/backup/sdk/component/BRPluginHandler;", "brPluginHandler", "Lcom/oplus/backup/sdk/common/host/BREngineConfig;", "config", "onCreate", "bundle", "onPreview", "onPrepare", "onBackup", "onPause", "onContinue", "onCancel", "onDestroy", "maxCount", "I", "", "maxSize", "J", "completeCount", "", "isCancel", "Z", "brEngineConfig", "Lcom/oplus/backup/sdk/common/host/BREngineConfig;", "bRPluginHandler", "Lcom/oplus/backup/sdk/component/BRPluginHandler;", "Lcom/oplus/aiunit/vision/i4a;", "currentComponent", "Lcom/oplus/aiunit/vision/i4a;", "", "Lcom/oplus/aiunit/vision/gn1;", "components", "[Lcom/oplus/aiunit/vision/gn1;", "lastUpdateTime", "errorCode", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "phoneclonepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GallerySysDataBackupPlugin extends BackupPlugin {
    public static final a Companion = new a();
    public static final String TAG = "GallerySysDataBackupPlugin";
    private BRPluginHandler bRPluginHandler;
    private BREngineConfig brEngineConfig;
    private int completeCount;
    private final gn1[] components = zi1.f();
    private i4a currentComponent;
    private int errorCode;
    private boolean isCancel;
    private long lastUpdateTime;
    private int maxCount;
    private long maxSize;

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $componentCompleteCount;
        final /* synthetic */ GallerySysDataBackupPlugin this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, GallerySysDataBackupPlugin gallerySysDataBackupPlugin) {
            super(0);
            this.$componentCompleteCount = i;
            this.this$0 = gallerySysDataBackupPlugin;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onBackup, updateProgress, componentCount=" + this.$componentCompleteCount + " allCount=" + (this.this$0.completeCount + this.$componentCompleteCount);
        }
    }

    /* compiled from: GallerySysDataBackupPlugin.kt */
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

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ GallerySysDataBackupPlugin this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(GallerySysDataBackupPlugin gallerySysDataBackupPlugin, long j) {
            super(0);
            this.this$0 = gallerySysDataBackupPlugin;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("initBRInfo, maxSize = ");
            sb.append(this.this$0.maxSize);
            sb.append(", maxCount = ");
            sb.append(this.this$0.maxCount);
            sb.append(", costTime = ");
            return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
        }
    }

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onBackup";
        }
    }

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Bundle $progressBundle;
        final /* synthetic */ GallerySysDataBackupPlugin $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(GallerySysDataBackupPlugin gallerySysDataBackupPlugin, Bundle bundle) {
            super(1);
            this.$this_runCatching = gallerySysDataBackupPlugin;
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
            this.$this_runCatching.freshIfNeed(this.$progressBundle, i);
        }
    }

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ gn1 $component;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(gn1 gn1, long j) {
            super(0);
            this.$component = gn1;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onBackup, component=");
            sb.append(this.$component);
            sb.append(", costTime=");
            return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
        }
    }

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBackup] error: " + this.$it;
        }
    }

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCancel";
        }
    }

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCreate";
        }
    }

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $resultBundle;
        final /* synthetic */ GallerySysDataBackupPlugin $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Bundle bundle, GallerySysDataBackupPlugin gallerySysDataBackupPlugin) {
            super(0);
            this.$resultBundle = bundle;
            this.$this_runCatching = gallerySysDataBackupPlugin;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDestroy] resultBundle: " + this.$resultBundle + " maxCount: " + this.$this_runCatching.maxCount + " completeCount: " + this.$this_runCatching.completeCount;
        }
    }

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroy, error: " + this.$it;
        }
    }

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $prepareBundle;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Bundle bundle) {
            super(0);
            this.$prepareBundle = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPrepare] prepareBundle: " + this.$prepareBundle;
        }
    }

    /* compiled from: GallerySysDataBackupPlugin.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $previewBundle;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(Bundle bundle) {
            super(0);
            this.$previewBundle = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPreview] previewBundle: " + this.$previewBundle;
        }
    }

    /* access modifiers changed from: private */
    public final void freshIfNeed(Bundle bundle, int i2) {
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
        long currentTimeMillis = System.currentTimeMillis();
        gn1[] gn1Arr = this.components;
        long j2 = 0;
        int i2 = 0;
        for (gn1 gn1 : gn1Arr) {
            aj1 d2 = gn1.d();
            kg8.i(TAG, new c(gn1, d2), 2);
            j2 += d2.f1949a;
            i2 += d2.b;
        }
        this.maxSize = j2;
        this.maxCount = i2;
        kg8.i(TAG, new d(this, currentTimeMillis), 2);
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onBackup(Bundle bundle) {
        String str;
        String str2;
        boolean z;
        Object obj;
        int i2;
        aj1 d2;
        kg8.i(TAG, e.INSTANCE, 2);
        BREngineConfig bREngineConfig = this.brEngineConfig;
        if (bREngineConfig != null) {
            str = bREngineConfig.getBackupRootPath();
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
            kg8.K(TAG, "[onBackup] rootPath is null!", null);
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
                    f fVar = new f(this, bundle2);
                    gn1.getClass();
                    Intrinsics.checkNotNullParameter(fVar, TrackHelper.KEY_ACTION_NAME);
                    gn1.f4660a = fVar;
                    long currentTimeMillis = System.currentTimeMillis();
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String a2 = gn1.a(context, this, str);
                    kg8.i(TAG, new g(gn1, currentTimeMillis), 2);
                    i4a i4a = this.currentComponent;
                    if (i4a == null || (d2 = i4a.d()) == null) {
                        i2 = 1;
                    } else {
                        i2 = d2.b;
                    }
                    if (Intrinsics.areEqual("success", a2)) {
                        this.completeCount += i2;
                    } else {
                        i4a i4a2 = this.currentComponent;
                        Intrinsics.checkNotNull(i4a2, "null cannot be cast to non-null type com.oplus.gallery.phoneclonepage.br.BaseBRComponent");
                        this.errorCode = cj1.d((gn1) i4a2, this.errorCode);
                    }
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
                kg8.u(TAG, null, new h(r13), 2);
                return;
            }
            return;
        }
        kg8.e(TAG, "backupSource not BackupRestore or PhoneClone", null);
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onCancel(Bundle bundle) {
        kg8.i(TAG, i.INSTANCE, 2);
        this.isCancel = true;
        i4a i4a = this.currentComponent;
        if (i4a != null) {
            i4a.onCancel();
        }
    }

    @Override // com.oplus.backup.sdk.component.plugin.AbstractPlugin
    public void onCreate(Context context, BRPluginHandler bRPluginHandler, BREngineConfig bREngineConfig) {
        super.onCreate(context, bRPluginHandler, bREngineConfig);
        kg8.i(TAG, j.INSTANCE, 2);
        this.completeCount = 0;
        this.isCancel = false;
        this.brEngineConfig = bREngineConfig;
        this.bRPluginHandler = bRPluginHandler;
        initBRInfo();
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public Bundle onDestroy(Bundle bundle) {
        Object obj;
        Bundle bundle2 = new Bundle();
        try {
            Result.Companion companion = Result.Companion;
            int b2 = cj1.b(this.maxCount, this.completeCount, this.errorCode, this.isCancel);
            if (b2 == 2) {
                bundle2.putInt(ProgressHelper.BR_ERROR_CODE, this.errorCode);
                bundle2.putString(ProgressHelper.BR_ERROR_MSG, "");
            }
            ProgressHelper.putBRResult(bundle2, b2);
            ProgressHelper.putMaxCount(bundle2, this.maxCount);
            ProgressHelper.putCompletedCount(bundle2, this.completeCount);
            kg8.i(TAG, new k(bundle2, this), 2);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.u(TAG, null, new l(r6), 2);
        }
        return bundle2;
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public Bundle onPrepare(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(ProgressHelper.MAX_COUNT, this.maxCount);
        kg8.i(TAG, new m(bundle2), 2);
        return bundle2;
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public Bundle onPreview(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        ProgressHelper.putMaxCount(bundle2, this.maxCount);
        ProgressHelper.putPreviewDataSize(bundle2, this.maxSize);
        kg8.i(TAG, new n(bundle2), 2);
        return bundle2;
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onContinue(Bundle bundle) {
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onPause(Bundle bundle) {
    }
}
