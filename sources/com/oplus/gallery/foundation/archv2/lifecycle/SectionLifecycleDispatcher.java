package com.oplus.gallery.foundation.archv2.lifecycle;

import com.oplus.aiunit.vision.bla;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SectionLifecycleDispatcher.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/archv2/lifecycle/SectionLifecycleDispatcher;", "Lcom/oplus/gallery/foundation/archv2/lifecycle/BaseLifecycleDispatcher;", "Lcom/oplus/aiunit/vision/bla;", "", "<init>", "()V", "libarchv2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSectionLifecycleDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionLifecycleDispatcher.kt\ncom/oplus/gallery/foundation/archv2/lifecycle/SectionLifecycleDispatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1549#2:113\n1620#2,3:114\n1855#2,2:117\n1549#2:119\n1620#2,3:120\n1855#2,2:123\n1549#2:125\n1620#2,3:126\n1855#2,2:129\n1549#2:131\n1620#2,3:132\n1855#2,2:135\n1549#2:137\n1620#2,3:138\n1855#2,2:141\n1549#2:143\n1620#2,3:144\n1855#2,2:147\n1549#2:149\n1620#2,3:150\n1855#2,2:153\n1549#2:155\n1620#2,3:156\n1855#2,2:159\n*S KotlinDebug\n*F\n+ 1 SectionLifecycleDispatcher.kt\ncom/oplus/gallery/foundation/archv2/lifecycle/SectionLifecycleDispatcher\n*L\n36#1:113\n36#1:114,3\n36#1:117,2\n47#1:119\n47#1:120,3\n47#1:123,2\n58#1:125\n58#1:126,3\n58#1:129,2\n69#1:131\n69#1:132,3\n69#1:135,2\n80#1:137\n80#1:138,3\n80#1:141,2\n90#1:143\n90#1:144,3\n90#1:147,2\n97#1:149\n97#1:150,3\n97#1:153,2\n104#1:155\n104#1:156,3\n104#1:159,2\n*E\n"})
/* loaded from: classes9.dex */
public final class SectionLifecycleDispatcher extends BaseLifecycleDispatcher<bla> {
    /* Return type fixed from 'com.oplus.gallery.foundation.archv2.lifecycle.SectionLifecycleOwner' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.tca] */
    @Override // com.oplus.gallery.foundation.archv2.lifecycle.BaseLifecycleDispatcher
    public final SectionLifecycleOwner<bla> c(bla bla) {
        bla bla2 = bla;
        Intrinsics.checkNotNullParameter(bla2, "observer");
        SectionLifecycleOwner<bla> c = super.c(bla2);
        bla2.R(c.b);
        return c;
    }
}
