package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.basebiz.task.a;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ItemViewData.kt */
@SourceDebugExtension({"SMAP\nItemViewData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemViewData.kt\ncom/oplus/gallery/business_lib/ui/view/ItemViewData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
/* loaded from: classes8.dex */
public class vbb extends uln implements f2a {

    /* renamed from: a  reason: collision with root package name */
    public final long f11177a;
    public int b;
    public String c;
    public a d;
    public final ExtraMap e;

    public /* synthetic */ vbb(String str, int i, long j, int i2, ExtraMap extraMap) {
        this(str, i, "", j, i2, null, null, extraMap);
    }

    public void b(vbb vbb) {
        setPosition(vbb.getPosition());
        this.b = vbb.b;
        this.c = vbb.c;
        setModelType(vbb.getModelType());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof vbb)) {
            return false;
        }
        vbb vbb = (vbb) obj;
        if (!Intrinsics.areEqual(getId(), vbb.getId()) || getPosition() != vbb.getPosition() || this.b != vbb.b || !Intrinsics.areEqual(this.c, vbb.c) || !Intrinsics.areEqual(getModelType(), vbb.getModelType())) {
            return false;
        }
        ExtraMap extraMap = this.e;
        if (!Intrinsics.areEqual(extraMap.get((Object) "isFavorite"), vbb.e.get((Object) "isFavorite")) || !Intrinsics.areEqual(extraMap.get((Object) "mediaIconType"), vbb.e.get((Object) "mediaIconType")) || !Intrinsics.areEqual(extraMap.get((Object) "thumbRotation"), vbb.e.get((Object) "thumbRotation")) || !Intrinsics.areEqual(extraMap.get((Object) AlbumViewData.SUPPORT_COVER_CROP_RECT), vbb.e.get((Object) AlbumViewData.SUPPORT_COVER_CROP_RECT)) || !Intrinsics.areEqual(extraMap.get((Object) "isSelected"), vbb.e.get((Object) "isSelected"))) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.f2a
    public final Bitmap getAdjustBitmap() {
        a aVar = this.d;
        if (aVar != null) {
            return aVar.f;
        }
        return null;
    }

    public int hashCode() {
        int i;
        int i2 = this.b * 31;
        String str = this.c;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return this.e.hashCode() + ((i2 + i) * 31);
    }

    @Override // com.oplus.aiunit.vision.uln
    public boolean isContentEquals(uln uln) {
        if (!(uln instanceof vbb)) {
            return false;
        }
        vbb vbb = (vbb) uln;
        if (!Intrinsics.areEqual(getId(), vbb.getId()) || this.b != vbb.b || !Intrinsics.areEqual(this.c, vbb.c) || !Intrinsics.areEqual(getModelType(), vbb.getModelType()) || !Intrinsics.areEqual(this.d, vbb.d) || !Intrinsics.areEqual(this.e.get((Object) "fileSize"), vbb.e.get((Object) "fileSize"))) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.uln
    public final boolean isThumbnailSame(uln uln) {
        if (!(uln instanceof vbb)) {
            return false;
        }
        return Intrinsics.areEqual(this.d, ((vbb) uln).d);
    }

    @Override // com.oplus.aiunit.vision.uln
    public boolean needUpdateUI(uln uln) {
        if (!(uln instanceof vbb)) {
            return true;
        }
        vbb vbb = (vbb) uln;
        if (!Intrinsics.areEqual(getId(), vbb.getId())) {
            return true;
        }
        ExtraMap extraMap = this.e;
        if (!Intrinsics.areEqual(extraMap.get((Object) "dateModifiedInSec"), vbb.e.get((Object) "dateModifiedInSec")) || !Intrinsics.areEqual(extraMap.get((Object) "fileSize"), vbb.e.get((Object) "fileSize")) || !Intrinsics.areEqual(extraMap.get((Object) "isFavorite"), vbb.e.get((Object) "isFavorite")) || !Intrinsics.areEqual(extraMap.get((Object) "mediaIconType"), vbb.e.get((Object) "mediaIconType")) || !Intrinsics.areEqual(extraMap.get((Object) "thumbRotation"), vbb.e.get((Object) "thumbRotation")) || !Intrinsics.areEqual(extraMap.get((Object) AlbumViewData.SUPPORT_COVER_CROP_RECT), vbb.e.get((Object) AlbumViewData.SUPPORT_COVER_CROP_RECT)) || !Intrinsics.areEqual(extraMap.get((Object) "isSelected"), vbb.e.get((Object) "isSelected")) || !Intrinsics.areEqual(extraMap.get((Object) "videoDurationText"), vbb.e.get((Object) "videoDurationText"))) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "version=" + this.f11177a + ", position=" + getPosition() + ", id=" + getId() + ", mediaType=" + this.b + ", modelType=" + getModelType();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vbb(String str, int i, String str2, long j, int i2, String str3, a aVar, ExtraMap extraMap) {
        super(str, i, str2);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "modelType");
        Intrinsics.checkNotNullParameter(extraMap, "supportedAbilities");
        this.f11177a = j;
        this.b = i2;
        this.c = str3;
        this.d = aVar;
        this.e = extraMap;
    }
}
