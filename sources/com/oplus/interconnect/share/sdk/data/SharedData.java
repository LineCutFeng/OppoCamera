package com.oplus.interconnect.share.sdk.data;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import watermelon.b;
import watermelon.cherry;

/* compiled from: SharedData.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\u0018B\u001d\b\u0016\u0012\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0019\"\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u001aJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/SharedData;", "", "Lcom/oplus/interconnect/share/sdk/data/SharedRecord;", "record", "", "addRecord", "(Lcom/oplus/interconnect/share/sdk/data/SharedRecord;)V", "", "getRecords", "()Ljava/util/List;", "", "getPkgNames", "geSharedDataName", "()Ljava/lang/String;", "", "mRecords", "Ljava/util/List;", "mMultiChannelPkgNames", "name", "Ljava/lang/String;", "Lwatermelon/b;", "logger", "Lwatermelon/b;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "", "([Lcom/oplus/interconnect/share/sdk/data/SharedRecord;)V", "share-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class SharedData {
    private final b logger;
    private final List<String> mMultiChannelPkgNames;
    private final List<SharedRecord> mRecords;
    private final String name;

    public SharedData() {
        this(null, null, null, 7, null);
    }

    public final void addRecord(SharedRecord sharedRecord) {
        b bVar = this.logger;
        bVar.getClass();
        bVar.a("addRecord: records = " + sharedRecord, cherry.carambola.f16403carambola);
        this.mRecords.add(sharedRecord);
    }

    public final String geSharedDataName() {
        return this.name;
    }

    public final List<String> getPkgNames() {
        b bVar = this.logger;
        bVar.getClass();
        bVar.a("getPkgNames: pkgNames " + this.mMultiChannelPkgNames, cherry.carambola.f16403carambola);
        return this.mMultiChannelPkgNames;
    }

    public final List<SharedRecord> getRecords() {
        b bVar = this.logger;
        bVar.getClass();
        bVar.a("getRecords: records " + this.mRecords, cherry.carambola.f16403carambola);
        return this.mRecords;
    }

    public SharedData(List<SharedRecord> list, List<String> list2, String str) {
        this.mRecords = list;
        this.mMultiChannelPkgNames = list2;
        this.name = str;
        this.logger = b.a.a("SharedData");
    }

    public /* synthetic */ SharedData(List list, List list2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list, (i & 2) != 0 ? new ArrayList() : list2, (i & 4) != 0 ? "" : str);
    }

    public SharedData(SharedRecord... sharedRecordArr) {
        this(ArraysKt.toMutableList(sharedRecordArr), null, null, 6, null);
    }
}
