package com.oplus.aiunit.vision;

import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import okhttp3.httpdns.IpInfo;

/* compiled from: DnsCombineLogic.kt */
/* loaded from: classes6.dex */
public final class bp5 extends Lambda implements Function1<Pair<? extends DomainUnitEntity, ? extends List<? extends IpInfo>>, Boolean> {
    public static final bp5 INSTANCE = new bp5();

    public bp5() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends DomainUnitEntity, ? extends List<? extends IpInfo>> pair) {
        return Boolean.valueOf(invoke((Pair<DomainUnitEntity, ? extends List<IpInfo>>) pair));
    }

    public final boolean invoke(Pair<DomainUnitEntity, ? extends List<IpInfo>> pair) {
        if ((pair != null ? pair.getFirst() : null) == null) {
            return false;
        }
        Collection collection = (Collection) pair.getSecond();
        return !(collection == null || collection.isEmpty());
    }
}
