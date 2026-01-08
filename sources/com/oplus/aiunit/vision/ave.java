package com.oplus.aiunit.vision;

import com.coe.expr.ExpressionException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OutUriConvert.kt */
@SourceDebugExtension({"SMAP\nOutUriConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutUriConvert.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/PathsToFilePathsConvert\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n1855#2,2:185\n*S KotlinDebug\n*F\n+ 1 OutUriConvert.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/PathsToFilePathsConvert\n*L\n176#1:185,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ave implements s7a {
    public static final void a(char c) {
        throw new ExpressionException("Invalid token '" + c + '\'');
    }

    /* renamed from: b */
    public Pair convert(Collection collection) {
        if (collection == null) {
            return null;
        }
        Pair pair = new Pair(new ArrayList(), new ArrayList());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            qlc h = fwb.h((fue) it.next());
            if (h != null) {
                ((ArrayList) pair.getFirst()).add(h.w());
                ((ArrayList) pair.getSecond()).add(h.e());
            }
        }
        return pair;
    }
}
