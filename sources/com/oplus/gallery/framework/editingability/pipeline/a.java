package com.oplus.gallery.framework.editingability.pipeline;

import android.os.Message;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.i88;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.wr3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class a extends Lambda implements Function1<Message, Unit> {
    final /* synthetic */ i88 this$0;

    /* compiled from: FramePipelineDriver.kt */
    /* renamed from: com.oplus.gallery.framework.editingability.pipeline.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0826a extends Lambda implements Function0<String> {
        final /* synthetic */ int $requestCode;
        final /* synthetic */ i88 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0826a(i88 i88, int i) {
            super(0);
            this.this$0 = i88;
            this.$requestCode = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[pipelinesRender] ----sessionName = ");
            sb.append(this.this$0.b.f8285a);
            sb.append("---- requestCode = ");
            return cic.a(sb, this.$requestCode, " ------------------------ >>> start");
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $pipelinesRenderStartTime;
        final /* synthetic */ int $requestCode;
        final /* synthetic */ i88 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(i88 i88, int i, long j) {
            super(0);
            this.this$0 = i88;
            this.$requestCode = i;
            this.$pipelinesRenderStartTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[pipelinesRender] ----sessionName = ");
            sb.append(this.this$0.b.f8285a);
            sb.append("---- requestCode = ");
            sb.append(this.$requestCode);
            sb.append(" ------------------------ <<< end,CostTime=");
            long j = this.$pipelinesRenderStartTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(i88 i88) {
        super(1);
        this.this$0 = i88;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Message message) {
        invoke(message);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r11v22, types: [T, com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame] */
    /* JADX WARN: Type inference failed for: r8v24, types: [T, java.lang.Object, com.oplus.gallery.framework.editingability.pipeline.frame.d] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r11v29, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x036e  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0460  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0485  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x049d  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x04a1  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x04a4  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x010f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x035b A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0241  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x024a  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0273  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0276  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(android.os.Message r34) {
        /*
        // Method dump skipped, instructions count: 1623
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.editingability.pipeline.a.invoke(android.os.Message):void");
    }
}
