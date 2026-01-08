package com.oplus.aiunit.vision;

import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DefaultLogger.kt */
@SourceDebugExtension({"SMAP\nDefaultLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$e$6\n+ 2 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n380#2:389\n1#3:390\n*S KotlinDebug\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$e$6\n*L\n323#1:389\n323#1:390\n*E\n"})
/* loaded from: classes9.dex */
public final class ta5 extends Lambda implements Function0<String> {
    final /* synthetic */ String $moduleName;
    final /* synthetic */ Function0<String> $msgBlock;
    final /* synthetic */ pa5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ta5(pa5 pa5, String str, Function0<String> function0) {
        super(0);
        this.this$0 = pa5;
        this.$moduleName = str;
        this.$msgBlock = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String a2;
        String str = this.$moduleName;
        String invoke = this.$msgBlock.invoke();
        return (str == null || (a2 = if3.a(str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, invoke)) == null) ? invoke : a2;
    }
}
