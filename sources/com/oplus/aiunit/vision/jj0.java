package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pdb;
import java.io.File;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumSetSortManager.kt */
@SourceDebugExtension({"SMAP\nAlbumSetSortManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetSortManager.kt\ncom/oplus/gallery/framework/abilities/album/AlbumSetSortManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,533:1\n1855#2,2:534\n1855#2,2:536\n1855#2,2:538\n1855#2,2:540\n1864#2,3:542\n1855#2,2:546\n1855#2,2:550\n1855#2,2:552\n1855#2,2:554\n1855#2,2:556\n1855#2,2:558\n1864#2,3:560\n1855#2,2:563\n1855#2,2:565\n1864#2,3:567\n215#3:545\n216#3:548\n1#4:549\n*S KotlinDebug\n*F\n+ 1 AlbumSetSortManager.kt\ncom/oplus/gallery/framework/abilities/album/AlbumSetSortManager\n*L\n111#1:534,2\n142#1:536,2\n150#1:538,2\n184#1:540,2\n198#1:542,3\n222#1:546,2\n245#1:550,2\n256#1:552,2\n288#1:554,2\n316#1:556,2\n332#1:558,2\n391#1:560,3\n406#1:563,2\n414#1:565,2\n428#1:567,3\n219#1:545\n219#1:548\n*E\n"})
/* loaded from: classes9.dex */
public final class jj0 {

    /* renamed from: a  reason: collision with root package name */
    public static final jj0 f5916a = new jj0();
    public static final ArrayList b = new ArrayList();

    static {
        new ArrayList();
    }

    @JvmStatic
    public static final void a(tt7 tt7) {
        Object obj;
        tt7[] u;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (tt7 == null || !tt7.e()) {
            return;
        }
        if (tt7.q()) {
            if (!tt7.d()) {
                kg8.o("AlbumSetSortManager", "failed to delete file", null);
            }
        } else if (tt7.p() && (u = tt7.u()) != null) {
            if (u.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                for (tt7 tt72 : u) {
                    a(tt72);
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
                Throwable r5 = Result.m102exceptionOrNullimpl(obj);
                if (r5 != null) {
                    kk.c("deleteFile exception:", r5, "AlbumSetSortManager", null);
                }
            }
        }
    }

    public static ArrayList b(String str) {
        Object obj;
        Boolean bool;
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            pdb.a[] aVarArr = (pdb.a[]) ydb.c(FilesKt__FileReadWriteKt.readText$default(new File(str), null, 1, null), hh0[].class);
            if (aVarArr != null) {
                Intrinsics.checkNotNull(aVarArr);
                bool = Boolean.valueOf(CollectionsKt.addAll(arrayList, aVarArr));
            } else {
                bool = null;
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.o("AlbumSetSortManager", "loadData exception, filePath=" + str, r0);
        }
        return arrayList;
    }
}
