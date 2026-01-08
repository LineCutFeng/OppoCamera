package com.oplus.aiunit.vision;

/* compiled from: RemoveWatermarkRequestObserver.kt */
/* loaded from: classes10.dex */
public final class nqi implements j9a {

    /* renamed from: a  reason: collision with root package name */
    public final xpa f7723a;
    public int b = -1;

    public nqi(xpa xpa) {
        this.f7723a = xpa;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0040, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, com.oplus.tbluniformeditor.plugins.watermark.data.Const.CMD_WATERMARK_ADD) == false) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005e, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5, com.oplus.tbluniformeditor.plugins.watermark.data.Const.CMD_WATERMARK_REMOVE) != false) goto L_0x0060;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0060, code lost:
        r0 = true;
     */
    @Override // com.oplus.aiunit.vision.j9a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(com.oplus.aiunit.vision.dy6 r10) {
        /*
            r9 = this;
            java.lang.String r0 = "effectRequestData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.oplus.aiunit.vision.yde r0 = r10.b
            java.lang.String r0 = r0.e()
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$k0 r1 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.k0.f14113a
            r1.getClass()
            java.lang.String r1 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.k0.b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0062
            com.oplus.gallery.photoeditor.editingvvm.EffectRequestType r0 = com.oplus.gallery.photoeditor.editingvvm.EffectRequestType.REMOVE
            com.oplus.gallery.photoeditor.editingvvm.EffectRequestType r3 = r10.d
            if (r3 != r0) goto L_0x0022
            r4 = r2
            goto L_0x0023
        L_0x0022:
            r4 = r1
        L_0x0023:
            r5 = 0
            java.lang.String r6 = "global_key_execute_command"
            com.oplus.aiunit.vision.yde r7 = r10.b
            if (r4 == 0) goto L_0x0042
            androidx.collection.ArrayMap r4 = r7.d()
            java.lang.Object r4 = r4.get(r6)
            boolean r8 = r4 instanceof java.lang.String
            if (r8 == 0) goto L_0x0039
            java.lang.String r4 = (java.lang.String) r4
            goto L_0x003a
        L_0x0039:
            r4 = r5
        L_0x003a:
            java.lang.String r8 = "cmd_add"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r8)
            if (r4 != 0) goto L_0x0060
        L_0x0042:
            if (r3 != r0) goto L_0x0046
            r0 = r2
            goto L_0x0047
        L_0x0046:
            r0 = r1
        L_0x0047:
            if (r0 != 0) goto L_0x0062
            androidx.collection.ArrayMap r0 = r7.d()
            java.lang.Object r0 = r0.get(r6)
            boolean r3 = r0 instanceof java.lang.String
            if (r3 == 0) goto L_0x0058
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
        L_0x0058:
            java.lang.String r0 = "cmd_remove"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L_0x0062
        L_0x0060:
            r0 = r2
            goto L_0x0063
        L_0x0062:
            r0 = r1
        L_0x0063:
            if (r0 == 0) goto L_0x006a
            int r10 = r10.c
            r9.b = r10
            return r2
        L_0x006a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nqi.a(com.oplus.aiunit.vision.dy6):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.j9a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(com.oplus.aiunit.vision.ioa r5) {
        /*
            r4 = this;
            java.lang.String r0 = "texture"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5 instanceof com.oplus.aiunit.vision.yah
            r1 = 0
            if (r0 == 0) goto L_0x004c
            com.oplus.aiunit.vision.yah r5 = (com.oplus.aiunit.vision.yah) r5
            int r5 = r5.q
            java.lang.String r0 = "isRemoveWatermarkTexture requestCode="
            java.lang.String r2 = " removeWatermarkRequestCode="
            java.lang.StringBuilder r0 = com.oplus.aiunit.vision.be8.a(r0, r5, r2)
            int r2 = r4.b
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "PreviewVM"
            com.oplus.aiunit.vision.kg8.A(r2, r0)
            r0 = 1
            com.oplus.aiunit.vision.xpa r2 = r4.f7723a
            if (r2 == 0) goto L_0x0048
            java.lang.String r3 = "OperatingVM/ImagePack"
            java.lang.Object r2 = com.oplus.aiunit.vision.han.b(r2, r3)
            com.oplus.aiunit.vision.z86 r2 = (com.oplus.aiunit.vision.z86) r2
            if (r2 == 0) goto L_0x0048
            com.oplus.aiunit.vision.jsn r2 = r2.b
            if (r2 == 0) goto L_0x003f
            boolean r2 = r2.i()
            if (r2 != r0) goto L_0x003f
            r2 = r0
            goto L_0x0040
        L_0x003f:
            r2 = r1
        L_0x0040:
            if (r2 == 0) goto L_0x0048
            int r4 = r4.b
            if (r5 != r4) goto L_0x0048
            r4 = r0
            goto L_0x0049
        L_0x0048:
            r4 = r1
        L_0x0049:
            if (r4 == 0) goto L_0x004c
            r1 = r0
        L_0x004c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nqi.b(com.oplus.aiunit.vision.ioa):boolean");
    }
}
