package com.oplus.aiunit.vision;

import android.os.Message;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class f88 extends Lambda implements Function1<Message, Unit> {
    final /* synthetic */ i88 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f88(i88 i88) {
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

    /* JADX WARNING: Removed duplicated region for block: B:11:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(android.os.Message r6) {
        /*
            r5 = this;
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.oplus.aiunit.vision.i88 r5 = r5.this$0
            com.oplus.aiunit.vision.se8 r5 = r5.e
            r5.getClass()
            com.oplus.aiunit.vision.xe8 r6 = com.oplus.aiunit.vision.xe8.INSTANCE
            java.lang.String r0 = "Editor#GLEngine"
            r1 = 3
            com.oplus.aiunit.vision.kg8.c(r0, r1, r6)
            com.oplus.aiunit.vision.je8 r6 = r5.c
            boolean r0 = r6.e
            r2 = 0
            java.lang.String r3 = "GLContext"
            r4 = 1
            if (r0 != 0) goto L_0x0025
            com.oplus.aiunit.vision.ie8 r6 = com.oplus.aiunit.vision.ie8.INSTANCE
            r0 = 4
            com.oplus.aiunit.vision.kg8.s(r3, r1, r2, r6, r0)
            goto L_0x0036
        L_0x0025:
            android.opengl.EGLContext r0 = r6.c
            android.opengl.EGLSurface r1 = r6.d
            com.oplus.gallery.foundation.opengl2.spec.EditingEglSpec r6 = r6.b
            boolean r6 = r6.eglMakeCurrent(r0, r1, r1)
            if (r6 != 0) goto L_0x0038
            java.lang.String r6 = "[threadMakeCurrentContext], eglMakeCurrent false"
            com.oplus.aiunit.vision.kg8.o(r3, r6, r2)
        L_0x0036:
            r6 = 0
            goto L_0x0039
        L_0x0038:
            r6 = r4
        L_0x0039:
            if (r6 != 0) goto L_0x003c
            goto L_0x0048
        L_0x003c:
            com.oplus.aiunit.vision.cf8 r6 = new com.oplus.aiunit.vision.cf8
            r6.<init>()
            r5.b = r6
            r6.a()
            r5.l = r4
        L_0x0048:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f88.invoke(android.os.Message):void");
    }
}
