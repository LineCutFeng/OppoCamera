package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MediaFileMetaDataConvertor.kt */
@SourceDebugExtension({"SMAP\nMediaFileMetaDataConvertor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaFileMetaDataConvertor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MediaFileMetaDataConvertor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n1194#2,2:232\n1222#2,4:234\n1855#2,2:238\n*S KotlinDebug\n*F\n+ 1 MediaFileMetaDataConvertor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MediaFileMetaDataConvertor\n*L\n90#1:232,2\n90#1:234,4\n92#1:238,2\n*E\n"})
/* loaded from: classes9.dex */
public final class zkc {

    /* renamed from: a  reason: collision with root package name */
    public final List<a> f13037a;
    public final List<ykc> b;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public zkc(ArrayList arrayList, ArrayList arrayList2) {
        Intrinsics.checkNotNullParameter(arrayList, "imageFileList");
        Intrinsics.checkNotNullParameter(arrayList2, "abandonList");
        this.f13037a = arrayList;
        this.b = arrayList2;
    }

    public final void a(a aVar, ykc ykc) {
        boolean z;
        if (!aVar.o()) {
            this.g.add(ykc);
            if (bi8.o()) {
                StringBuilder sb = new StringBuilder("classifyDeleteTypeMetaFile,       origin=");
                sb.append(aVar.H);
                sb.append(" result=no gid,      file=");
                zr2.e(sb, aVar.F, "MediaFileMetaDataConvertor", null);
                return;
            }
            return;
        }
        if (aVar.P != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.e.add(ykc);
            if (bi8.o()) {
                StringBuilder sb2 = new StringBuilder("classifyDeleteTypeMetaFile,       origin=");
                sb2.append(aVar.H);
                sb2.append(" result=del,         file=");
                zr2.e(sb2, aVar.F, "MediaFileMetaDataConvertor", null);
                return;
            }
            return;
        }
        this.h.add(ykc);
        if (bi8.o()) {
            StringBuilder sb3 = new StringBuilder("classifyDeleteTypeMetaFile,       origin=");
            sb3.append(aVar.H);
            sb3.append(" result=no version,  file=");
            zr2.e(sb3, aVar.F, "MediaFileMetaDataConvertor", null);
        }
    }
}
