package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition;

/* loaded from: classes11.dex */
public class MeicamVideoTransition extends BaseTransition implements Cloneable {
    private static final String TAG = "MeicamVideoTransition";
    private int mType;

    public MeicamVideoTransition(String str, int i) {
        super(str);
        this.mType = i;
    }

    public int getType() {
        return this.mType;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0043 A[RETURN] */
    @Override // java.lang.Object
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.MeicamVideoTransition clone() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r2 = r0.toJson(r5)     // Catch: Exception -> 0x0019
            java.lang.Class r3 = r5.getClass()     // Catch: Exception -> 0x0017
            java.lang.Object r0 = r0.fromJson(r2, r3)     // Catch: Exception -> 0x0017
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.MeicamVideoTransition r0 = (com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.MeicamVideoTransition) r0     // Catch: Exception -> 0x0017
            r1 = r0
            goto L_0x0033
        L_0x0017:
            r0 = move-exception
            goto L_0x001b
        L_0x0019:
            r0 = move-exception
            r2 = r1
        L_0x001b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "clone, json = "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = ", failed:"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "MeicamVideoTransition"
            com.oplus.aiunit.vision.kg8.o(r3, r2, r0)
        L_0x0033:
            if (r1 != 0) goto L_0x0043
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.MeicamVideoTransition r0 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.MeicamVideoTransition
            java.lang.String r1 = r5.getName()
            int r5 = r5.getType()
            r0.<init>(r1, r5)
            return r0
        L_0x0043:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.MeicamVideoTransition.clone():com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.MeicamVideoTransition");
    }
}
