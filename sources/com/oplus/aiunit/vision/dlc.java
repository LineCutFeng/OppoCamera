package com.oplus.aiunit.vision;

import com.oplus.cloudkitlib.metadata.DirtyBackupData;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.k;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaFlow.kt */
/* loaded from: classes9.dex */
public final class dlc implements g4a<ykc> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f3322a;

    /* compiled from: MediaFlow.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<DirtyBackupData.BackupDataErrorType, List<ykc>> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final List<ykc> invoke(DirtyBackupData.BackupDataErrorType backupDataErrorType) {
            Intrinsics.checkNotNullParameter(backupDataErrorType, "it");
            return new ArrayList();
        }
    }

    public dlc(k kVar) {
        this.f3322a = kVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.aiunit.vision.ykc>] */
    @Override // com.oplus.aiunit.vision.g4a
    public final e5i a(List<? extends ykc> list) {
        Intrinsics.checkNotNullParameter(list, "errorDataList");
        return new e5i(((List) this.f3322a.j.computeIfAbsent(DirtyBackupData.BackupDataErrorType.NEED_FETCH, new Function(a.INSTANCE) { // from class: com.oplus.aiunit.vision.clc

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function1 f2838a;

            {
                this.f2838a = r1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Function1 function1 = this.f2838a;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
            }
        })).addAll(list), 0);
    }
}
