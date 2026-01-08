package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ProcessChain.kt */
@SourceDebugExtension({"SMAP\nProcessChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessChain.kt\ncom/oplus/gallery/framework/abilities/download/processor/ProcessChain\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n1726#2,3:60\n*S KotlinDebug\n*F\n+ 1 ProcessChain.kt\ncom/oplus/gallery/framework/abilities/download/processor/ProcessChain\n*L\n35#1:60,3\n*E\n"})
/* loaded from: classes9.dex */
public final class w4i {

    /* renamed from: a  reason: collision with root package name */
    public final List<u5i> f11553a;
    public final String b;
    public u5i c;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.u5i> */
    /* JADX WARN: Multi-variable type inference failed */
    public w4i(List<? extends u5i> list, String str) {
        Intrinsics.checkNotNullParameter(list, "processors");
        Intrinsics.checkNotNullParameter(str, "businessName");
        this.f11553a = list;
        this.b = str;
    }

    public final void a() {
        kg8.e("ProcessChain", TrackHelper.KEY_CANCEL, null);
        u5i u5i = this.c;
        if (u5i != null) {
            u5i.a();
        }
    }

    public final c5i b() {
        c5i c5i = new c5i(ProcessResultCode.FAIL);
        List<u5i> list = this.f11553a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return c5i;
        }
        for (u5i u5i : list) {
            this.c = u5i;
            c5i d = u5i.d();
            b4j b4j = u5i.b;
            if (b4j != null) {
                b4j.a(d);
            }
            kg8.e("ProcessChain", "run, " + this.b + " currentProcessor=" + u5i + " result=" + d, null);
            if (!d.b) {
                return d;
            }
            c5i = d;
        }
        return c5i;
    }
}
