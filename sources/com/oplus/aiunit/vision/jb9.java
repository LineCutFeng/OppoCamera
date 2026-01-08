package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoEntranceHelper.kt */
/* loaded from: classes8.dex */
public final class jb9 implements z2a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ob9 f5822a;

    /* compiled from: GroupPhotoEntranceHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<finish> ALERT_END_TYPE return onEnter!";
        }
    }

    public jb9(ob9 ob9) {
        this.f5822a = ob9;
    }

    @Override // com.oplus.aiunit.vision.z2a
    public final void a(int i) {
        ob9 ob9 = this.f5822a;
        if (ob9.b) {
            kg8.e("GroupPhotoEntranceHelper", "[finish]:isDestroyed", null);
        } else if (mc9.g.f) {
            kg8.e("GroupPhotoEntranceHelper", "[finish]:isUpdating", null);
            ob9.a();
        } else {
            sum.a("[finish]:alertType->", i, "GroupPhotoEntranceHelper", null);
            if (i == 15 || i == 200) {
                kg8.i("GroupPhotoEntranceHelper", a.INSTANCE, 2);
                rb7 rb7 = ob9.e;
                if (rb7 != null) {
                    rb7.b();
                }
            } else {
                rb7 rb72 = ob9.e;
                if (rb72 != null) {
                    rb72.a(null);
                }
            }
            ob9.a();
        }
    }
}
