package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.album.MigrateStatus;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MyCacheAlbumSetModel.kt */
@SourceDebugExtension({"SMAP\nMyCacheAlbumSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyCacheAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/MyCacheAlbumSetModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,156:1\n1855#2,2:157\n*S KotlinDebug\n*F\n+ 1 MyCacheAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/MyCacheAlbumSetModel\n*L\n103#1:157,2\n*E\n"})
/* loaded from: classes9.dex */
public final class lgd extends vi0 implements ida {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f6756a;

    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00cf, code lost:
        if ((r17 & 512) == 512) goto L_0x00d3;
     */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x00ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public lgd(int r17, boolean r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 265
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lgd.<init>(int, boolean, boolean):void");
    }

    @Override // com.oplus.aiunit.vision.ida
    public final boolean isSupportMap() {
        return this.f6756a;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final long reload() {
        fk0.f4173a.getClass();
        if (fk0.j.compareTo(MigrateStatus.START) <= 0) {
            fk0.j = MigrateStatus.MIGRATING;
            fk0.n().sendEmptyMessage(1);
        }
        return super.reload();
    }
}
