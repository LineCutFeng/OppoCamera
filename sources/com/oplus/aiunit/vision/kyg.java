package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.coui.appcompat.poplist.PopupListItem;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.aiunit.vision.z2h;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FileUtils;

/* compiled from: PhotoSubMenuCreator.kt */
@SourceDebugExtension({"SMAP\nPhotoSubMenuCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSubMenuCreator.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoSubMenuCreator\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,318:1\n13309#2,2:319\n*S KotlinDebug\n*F\n+ 1 PhotoSubMenuCreator.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoSubMenuCreator\n*L\n68#1:319,2\n*E\n"})
/* loaded from: classes9.dex */
public final class kyg {

    /* renamed from: a  reason: collision with root package name */
    public final int f6536a;

    /* compiled from: PhotoSubMenuCreator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends PopupListItem {

        /* renamed from: a  reason: collision with root package name */
        public final String f6537a;
        public final Drawable b = null;
        public final boolean c = true;
        public final boolean d = false;
        public final int e;
        public final int f;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, int i, int i2) {
            super(null, str, false, false, i, true, null, null, null, -1, i2);
            Intrinsics.checkNotNullParameter(str, "itemTitle");
            this.f6537a = str;
            this.e = i;
            this.f = i2;
            setCheckable(false);
            setHintType(0);
            setRedDotAmount(i);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f6537a, aVar.f6537a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f6537a.hashCode() * 31;
            Drawable drawable = this.b;
            if (drawable == null) {
                i = 0;
            } else {
                i = drawable.hashCode();
            }
            return Integer.hashCode(this.f) + l65.a(this.e, rd5.a(this.d, rd5.a(this.c, (hashCode + i) * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PopupListWindowItem(itemTitle=");
            sb.append(this.f6537a);
            sb.append(", itemIconId=");
            sb.append(this.b);
            sb.append(", isItemEnable=");
            sb.append(this.c);
            sb.append(", checkable=");
            sb.append(this.d);
            sb.append(", tipsCount=");
            sb.append(this.e);
            sb.append(", mGroupId=");
            return kj1.a(sb, this.f, ')');
        }
    }

    /* compiled from: PhotoSubMenuCreator.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f6538a;
        public final List<c> b;

        public b(int i, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "menuItems");
            this.f6538a = i;
            this.b = arrayList;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f6538a == (bVar = (b) obj).f6538a && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Integer.hashCode(this.f6538a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SubMenu(parentMenuItem=");
            sb.append(this.f6538a);
            sb.append(", menuItems=");
            return irl.a(sb, this.b, ')');
        }
    }

    /* compiled from: PhotoSubMenuCreator.kt */
    /* loaded from: classes9.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f6539a;
        public final long b;
        public final int c;
        public final int d;
        public final int e;
        public boolean f;

        public c() {
            this(0, 0, 0, 0, 63);
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f6539a == (cVar = (c) obj).f6539a && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f) + l65.a(this.e, l65.a(this.d, l65.a(this.c, u8b.a(this.b, Integer.hashCode(this.f6539a) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SubMenuItem(action=");
            sb.append(this.f6539a);
            sb.append(", supportOperations=");
            sb.append(this.b);
            sb.append(", titleResId=");
            sb.append(this.c);
            sb.append(", iconResId=");
            sb.append(this.d);
            sb.append(", groupId=");
            sb.append(this.e);
            sb.append(", hasTips=");
            return lg2.c(sb, this.f, ')');
        }

        public c(int i, long j, int i2, int i3, int i4) {
            i = (i4 & 1) != 0 ? 0 : i;
            j = (i4 & 2) != 0 ? 0 : j;
            i2 = (i4 & 4) != 0 ? 0 : i2;
            i3 = (i4 & 8) != 0 ? 0 : i3;
            this.f6539a = i;
            this.b = j;
            this.c = i2;
            this.d = i3;
            this.e = 0;
            this.f = false;
        }
    }

    /* compiled from: PhotoSubMenuCreator.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6540a;

        static {
            int[] iArr = new int[PhotoInputArgumentsViewModel.DataSource.DataSet.values().length];
            try {
                iArr[PhotoInputArgumentsViewModel.DataSource.DataSet.PERSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoInputArgumentsViewModel.DataSource.DataSet.PET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoInputArgumentsViewModel.DataSource.DataSet.PERSON_PET_GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6540a = iArr;
        }
    }

    public kyg(int i) {
        this.f6536a = i;
    }

    public static c[] a(PhotoViewModel photoViewModel) {
        PhotoInputArgumentsViewModel.DataSource.DataSet dataSet;
        int i;
        int i2;
        PhotoMenuControlViewModel L;
        PhotoInputArgumentsViewModel.DataSource value;
        c[] cVarArr = new c[21];
        cVarArr[0] = new c(R$id.action_export_olive, 576460752303423488L, R$string.photopage_export_olive, 0, 48);
        cVarArr[1] = new c(R$id.action_google_pass_scan, 144115188075855872L, com.oplus.gallery.basebiz.R$string.title_google_pass_scan, 0, 48);
        cVarArr[2] = new c(R$id.action_set_cover, 18014398509481984L, R$string.photopage_popup_setas_album_cover, 0, 48);
        cVarArr[3] = new c(R$id.action_slideshow, 131072, R$string.picture3d_slideshow, 0, 48);
        int i3 = R$id.action_custom_remove_from_widget_list;
        int i4 = R$drawable.base_free_from_group_selector;
        cVarArr[4] = new c(i3, 137438953472L, 0, i4, 48);
        cVarArr[5] = new c(R$id.action_recommended_remove_from_widget_list, 2251799813685248L, 0, i4, 48);
        cVarArr[6] = new c(com.oplus.gallery.basebiz.R$id.action_remove_from_label, 8589934592L, com.oplus.gallery.basebiz.R$string.base_remove_from_label, R$drawable.base_ic_remove_selector, 48);
        cVarArr[7] = new c(R$id.action_export_video, FileUtils.ONE_PB, com.oplus.gallery.basebiz.R$string.base_export_video, 0, 48);
        cVarArr[8] = new c(R$id.action_save_to_gif, 17592186044416L, com.oplus.gallery.basebiz.R$string.gif_synthesis_item_save_name, 0, 48);
        int i5 = com.oplus.gallery.basebiz.R$id.action_free_face_from_group;
        if (photoViewModel == null || (L = photoViewModel.L()) == null || (value = L.c.J().f.getValue()) == null) {
            dataSet = null;
        } else {
            dataSet = value.l;
        }
        if (dataSet == null) {
            i = -1;
        } else {
            i = d.f6540a[dataSet.ordinal()];
        }
        if (i == 1) {
            i2 = com.oplus.gallery.basebiz.R$string.base_free_from_group;
        } else if (i == 2) {
            i2 = com.oplus.gallery.basebiz.R$string.not_they;
        } else if (i != 3) {
            i2 = com.oplus.gallery.basebiz.R$string.base_free_from_group;
        } else {
            i2 = com.oplus.gallery.basebiz.R$string.not_them;
        }
        cVarArr[9] = new c(i5, 262144, i2, i4, 48);
        cVarArr[10] = new c(com.oplus.gallery.basebiz.R$id.action_move_to, 2097152, com.oplus.gallery.basebiz.R$string.base_move_to_gallery, R$drawable.base_ic_move_to_selector, 48);
        cVarArr[11] = new c(R$id.action_copy_to, NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_SSH, com.oplus.gallery.basebiz.R$string.base_copy_to, 0, 48);
        cVarArr[12] = new c(R$id.action_rename_file, 34359738368L, com.oplus.gallery.basebiz.R$string.base_rename_photo, 0, 48);
        cVarArr[13] = new c(R$id.action_convert_photo_to_pdf, 72057594037927936L, com.oplus.gallery.basebiz.R$string.base_convert_photo_to_pdf_photopage, 0, 48);
        cVarArr[14] = new c(R$id.action_setas_wallpaper, 32, R$string.picture3d_popup_setas_wallpaper, com.oplus.gallery.photo_page.R$drawable.picture3d_setas_wallpaper_selector, 48);
        cVarArr[15] = new c(R$id.action_setas_contact, 16384, R$string.picture3d_popup_setas_contact, com.oplus.gallery.photo_page.R$drawable.picture3d_setas_contact_selector, 48);
        cVarArr[16] = new c(R$id.action_encrypt, 32768, com.oplus.gallery.basebiz.R$string.base_safe_encryption_nemu, com.oplus.gallery.photo_page.R$drawable.photopage_ic_menu_safe_box_selector, 48);
        int i6 = R$id.action_transform_to_sdr;
        int i7 = com.oplus.gallery.basebiz.R$string.base_transform_to_compatible_formats;
        cVarArr[17] = new c(i6, 4294967296L, i7, 0, 48);
        cVarArr[18] = new c(R$id.action_transform_heif_to_jpeg, 256, i7, 0, 48);
        cVarArr[19] = new c(R$id.action_open_in_system_player, 288230376151711744L, com.oplus.gallery.basebiz.R$string.base_open_in_system_player, 0, 48);
        cVarArr[20] = new c(com.oplus.gallery.basebiz.R$id.action_dlna, 67108864, com.oplus.gallery.basebiz.R$string.base_projection_play, 0, 48);
        return cVarArr;
    }

    public static int c(PhotoViewModel photoViewModel, c cVar) {
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(cVar, "subMenuItem");
        z2h.a value = ((z2h) photoViewModel.X().a(z2h.class)).d.getValue();
        long j = cVar.b;
        if ((j == 137438953472L || j == 2251799813685248L) && value != null) {
            return value.f;
        }
        return cVar.c;
    }

    public final b b(c[] cVarArr, qxc qxc) {
        Intrinsics.checkNotNullParameter(cVarArr, "presentMenuItems");
        Intrinsics.checkNotNullParameter(qxc, "menuState");
        ArrayList arrayList = new ArrayList();
        for (c cVar : cVarArr) {
            Integer valueOf = Integer.valueOf(cVar.f6539a);
            Map<Integer, com.oplus.gallery.photo_page.viewmodel.menucontrol.a> map = qxc.f;
            if (map.containsKey(valueOf)) {
                com.oplus.gallery.photo_page.viewmodel.menucontrol.a aVar = map.get(Integer.valueOf(cVar.f6539a));
                if (aVar != null) {
                    cVar.f = !(aVar.a() instanceof e.b);
                }
                arrayList.add(cVar);
            }
        }
        Unit unit = Unit.INSTANCE;
        return new b(this.f6536a, arrayList);
    }
}
