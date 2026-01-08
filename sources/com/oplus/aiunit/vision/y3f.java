package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.open.aipets.AIPetsClient;
import com.oplus.aiunit.open.aipets.AIPetsOrientation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PetClusterApi.kt */
@SourceDebugExtension({"SMAP\nPetClusterApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PetClusterApi.kt\ncom/oplus/gallery/foundation/ai/pet/PetClusterApi\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1855#2:164\n1856#2:166\n1855#2,2:167\n1855#2,2:169\n1#3:165\n*S KotlinDebug\n*F\n+ 1 PetClusterApi.kt\ncom/oplus/gallery/foundation/ai/pet/PetClusterApi\n*L\n52#1:164\n52#1:166\n79#1:167,2\n101#1:169,2\n*E\n"})
/* loaded from: classes9.dex */
public final class y3f {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12390a;
    public AIPetsClient b;

    public y3f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f12390a = context;
        if (bi8.f2380a) {
            AILog.init(context, true);
        }
        this.b = new AIPetsClient(context);
    }

    public static AIPetsOrientation a(int i) {
        if (i == 0) {
            return AIPetsOrientation.UP;
        }
        if (i == 90) {
            return AIPetsOrientation.LEFT;
        }
        if (i == 180) {
            return AIPetsOrientation.DOWN;
        }
        if (i != 270) {
            return AIPetsOrientation.UP;
        }
        return AIPetsOrientation.RIGHT;
    }
}
