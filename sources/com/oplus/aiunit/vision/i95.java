package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.supertext.core.data.LinkType;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: DeeplinkManager.kt */
@SourceDebugExtension({"SMAP\nDeeplinkManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeeplinkManager.kt\ncom/oplus/supertext/core/deeplink/DeeplinkManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n1855#2,2:119\n1855#2,2:121\n1855#2:123\n1855#2,2:124\n1856#2:126\n1855#2,2:127\n1855#2,2:129\n1855#2,2:131\n1855#2,2:133\n1855#2,2:135\n*S KotlinDebug\n*F\n+ 1 DeeplinkManager.kt\ncom/oplus/supertext/core/deeplink/DeeplinkManager\n*L\n44#1:119,2\n57#1:121,2\n71#1:123\n72#1:124,2\n71#1:126\n88#1:127,2\n89#1:129,2\n96#1:131,2\n105#1:133,2\n113#1:135,2\n*E\n"})
/* loaded from: classes5.dex */
public final class i95 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5397a;
    public final shl b;
    public final ArrayList<qnb> c;
    public final ArrayList<Integer> d = new ArrayList<>();
    public final ArrayList<Integer> e = new ArrayList<>();
    public int f = Integer.MAX_VALUE;

    public i95(Context context, shl shl, SuperTextView.b.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shl, "superTextConfig");
        Intrinsics.checkNotNullParameter(aVar, "popupItemClickListener");
        this.f5397a = context;
        this.b = shl;
        ArrayList<qnb> arrayList = new ArrayList<>();
        this.c = arrayList;
        LinkType linkType = LinkType.Phone;
        shl.getClass();
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        if (shl.f9932a.contains(linkType)) {
            arrayList.add(new z5f(aVar));
        }
        LinkType linkType2 = LinkType.Email;
        Intrinsics.checkNotNullParameter(linkType2, "linkType");
        ArrayList<LinkType> arrayList2 = shl.f9932a;
        if (arrayList2.contains(linkType2)) {
            arrayList.add(new b67(aVar));
        }
        LinkType linkType3 = LinkType.Web;
        Intrinsics.checkNotNullParameter(linkType3, "linkType");
        if (arrayList2.contains(linkType3)) {
            arrayList.add(new n1o(aVar));
        }
        LinkType linkType4 = LinkType.Address;
        Intrinsics.checkNotNullParameter(linkType4, "linkType");
        if (arrayList2.contains(linkType4)) {
            arrayList.add(new yu(aVar));
        }
    }

    public final LinkType a(String str) {
        Intrinsics.checkNotNullParameter(str, "inputString");
        for (qnb qnb : this.c) {
            if (qnb.b(str)) {
                return qnb.c();
            }
        }
        return LinkType.None;
    }

    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        String obj = StringsKt.trim((CharSequence) str).toString();
        for (qnb qnb : this.c) {
            if (qnb.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final int c(int i) {
        int i2 = 0;
        int i3 = 0;
        for (Number number : this.d) {
            if (i > number.intValue()) {
                i3++;
            }
        }
        for (Number number2 : this.e) {
            if (i > number2.intValue()) {
                i2++;
            }
        }
        return (i2 * 1) + (i3 * 5);
    }
}
