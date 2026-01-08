package com.oplus.cloudkitlib.metadata;

import android.content.Context;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.metadata.helper.CloudRecoveryRequestSource;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.g4a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lnl;
import com.oplus.aiunit.vision.sna;
import com.oplus.aiunit.vision.wn;
import com.oplus.aiunit.vision.x8b;
import com.oplus.cloudkitlib.metadata.BackupDataResult;
import com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbsMetadataFlow.kt */
@SourceDebugExtension({"SMAP\nAbsMetadataFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsMetadataFlow.kt\ncom/oplus/cloudkitlib/metadata/AbsMetadataFlow\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,476:1\n1855#2,2:477\n215#3,2:479\n*S KotlinDebug\n*F\n+ 1 AbsMetadataFlow.kt\ncom/oplus/cloudkitlib/metadata/AbsMetadataFlow\n*L\n194#1:477,2\n412#1:479,2\n*E\n"})
/* loaded from: classes7.dex */
public abstract class a<T extends wn<?>> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13282a;
    public final sna b;
    public volatile boolean d;
    public final CloudRecoveryRequestSource c = CloudRecoveryRequestSource.MANUAL;
    public final LinkedHashMap e = new LinkedHashMap();

    public a(Context context, sna sna) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sna, "syncAllow");
        this.f13282a = context;
        this.b = sna;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [T, com.oplus.aiunit.vision.lnl] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, com.oplus.aiunit.vision.lnl] */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x01cc, code lost:
        if (r1 == false) goto L_0x028b;
     */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.lnl A(int r22) {
        /*
        // Method dump skipped, instructions count: 673
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cloudkitlib.metadata.a.A(int):com.oplus.aiunit.vision.lnl");
    }

    public final void l(BackupDataResult.BackupError backupError, g4a<T> g4a) {
        Intrinsics.checkNotNullParameter(backupError, "error");
        Intrinsics.checkNotNullParameter(g4a, "backupErrorProcessor");
        this.e.put(backupError, g4a);
    }

    public final void m(boolean z, boolean z2) {
        kg8.e(v(), x8b.a("checkIfNeedPostMetaDataSync, isContainFailed=", z, ", isRetry=", z2), null);
        if (z && !z2) {
            y();
        }
    }

    public final CloudKitError n() {
        CloudKitError clearSysVersion = com.oplus.gallery.framework.abilities.ocloudsync.a.a().clearSysVersion(t(), w(), p());
        Intrinsics.checkNotNullExpressionValue(clearSysVersion, "clearSysVersion(...)");
        return clearSysVersion;
    }

    public abstract long o();

    public abstract CloudDataType p();

    public String q() {
        return null;
    }

    public abstract EnvConfig r();

    public abstract LinkedHashMap s();

    public abstract String t();

    public CloudRecoveryRequestSource u() {
        return this.c;
    }

    public abstract String v();

    public abstract String w();

    public void x(lnl lnl) {
        Intrinsics.checkNotNullParameter(lnl, "result");
    }

    public final void z(Integer num) {
        this.d = true;
        if (num == null) {
            com.oplus.gallery.framework.abilities.ocloudsync.a.a().stopRecoveryMetaData(t(), w(), p());
            com.oplus.gallery.framework.abilities.ocloudsync.a.a().stopBackupMetaData(t(), w(), p());
            return;
        }
        com.oplus.gallery.framework.abilities.ocloudsync.a.a().stopRecoveryMetaData(t(), w(), p(), 2, num.intValue());
        com.oplus.gallery.framework.abilities.ocloudsync.a.a().stopBackupMetaData(t(), w(), p(), 2, num.intValue());
    }

    public void y() {
    }
}
