package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.bj6;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoPermissionHelper.kt */
/* loaded from: classes10.dex */
public final class oc9 extends sve {
    public final Context d;
    public final a e = new a(this);
    public bj6.a f;

    /* compiled from: GroupPhotoPermissionHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a implements z2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ oc9 f7982a;

        /* compiled from: GroupPhotoPermissionHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.oc9$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0366a extends Lambda implements Function0<String> {
            public static final C0366a INSTANCE = new C0366a();

            public C0366a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[finish]:isDestroyed";
            }
        }

        public a(oc9 oc9) {
            this.f7982a = oc9;
        }

        @Override // com.oplus.aiunit.vision.z2a
        public final void a(int i) {
            oc9 oc9 = this.f7982a;
            if (oc9.b) {
                kg8.i("GroupPhotoPermissionHelper", C0366a.INSTANCE, 2);
                return;
            }
            if (i == 200) {
                bj6.a aVar = oc9.f;
                if (aVar != null) {
                    aVar.b();
                }
            } else {
                bj6.a aVar2 = oc9.f;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }
            oc9.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oc9(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = context;
    }
}
