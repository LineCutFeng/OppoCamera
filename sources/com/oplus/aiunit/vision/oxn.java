package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.bean.ItemType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkPersonalizedEditTextItem.kt */
/* loaded from: classes10.dex */
public final class oxn extends fy1 {

    /* renamed from: a  reason: collision with root package name */
    public ItemType f8268a;
    public String b;
    public String c;

    public /* synthetic */ oxn(int i, String str, String str2) {
        this(i, ItemType.NORMAL, str, str2);
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oxn(int i, ItemType itemType, String str, String str2) {
        super(i, true, false, false, 12, null);
        Intrinsics.checkNotNullParameter(itemType, "type");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "description");
        this.f8268a = itemType;
        this.b = str;
        this.c = str2;
    }
}
