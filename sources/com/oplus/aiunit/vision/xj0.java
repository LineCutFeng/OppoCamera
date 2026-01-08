package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumSetSyncManager.kt */
@SourceDebugExtension({"SMAP\nAlbumSetSyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetSyncManager.kt\ncom/oplus/gallery/framework/abilities/album/AlbumSetSyncManager$checkEmptyAlbumDirty$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2472:1\n1#2:2473\n*E\n"})
/* loaded from: classes9.dex */
public final class xj0 extends Lambda implements Function0<Result<? extends Unit>> {
    final /* synthetic */ ebi<Cursor> $queryReq;
    final /* synthetic */ long $time;
    final /* synthetic */ String $where;

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $where;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$where = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkEmptyAlbumDirty empty album " + this.$where;
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkEmptyAlbumDirty: root is empty";
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;
        final /* synthetic */ String $where;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, String str) {
            super(0);
            this.$time = j;
            this.$where = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("checkEmptyAlbumDirty end cost: ");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ", where: ");
            sb.append(this.$where);
            return sb.toString();
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;
        final /* synthetic */ String $where;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, String str) {
            super(0);
            this.$time = j;
            this.$where = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("checkEmptyAlbumDirty query err cost: ");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - j);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(this.$where);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xj0(ebi<Cursor> ebi, String str, long j) {
        super(0);
        this.$queryReq = ebi;
        this.$where = str;
        this.$time = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Result<? extends Unit> invoke() {
        return Result.m98boximpl(m57invoked1pmJ48());
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x010e  */
    /* renamed from: invoke-d1pmJ48  reason: not valid java name */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m57invoked1pmJ48() {
        /*
        // Method dump skipped, instructions count: 282
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xj0.m57invoked1pmJ48():java.lang.Object");
    }
}
