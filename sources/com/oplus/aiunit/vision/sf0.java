package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.content.res.AppCompatResources;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.R$drawable;
import com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumFilterMenuHelper.kt */
@SourceDebugExtension({"SMAP\nAlbumFilterMenuHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumFilterMenuHelper.kt\ncom/oplus/gallery/business_lib/ui/menu/AlbumFilterMenuHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,413:1\n1#2:414\n1855#3,2:415\n13309#4,2:417\n*S KotlinDebug\n*F\n+ 1 AlbumFilterMenuHelper.kt\ncom/oplus/gallery/business_lib/ui/menu/AlbumFilterMenuHelper\n*L\n215#1:415,2\n295#1:417,2\n*E\n"})
/* loaded from: classes8.dex */
public class sf0 {

    /* renamed from: a  reason: collision with root package name */
    public Activity f9883a;
    public final View b;
    public final cia c;
    public COUIPopupListWindow d;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public int i;
    public final ArrayList e = new ArrayList();
    public int j = 6;

    public sf0(Activity activity, View view, int i, cia cia) {
        String[] strArr;
        Map<DataFilterType$DataFilterProperty, Set<Integer>> i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Resources resources;
        Resources resources2;
        Resources resources3;
        Resources resources4;
        Resources resources5;
        Resources resources6;
        Resources resources7;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.g = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.h = arrayList3;
        this.f9883a = activity;
        this.b = view;
        this.c = cia;
        COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(this.f9883a);
        cOUIPopupListWindow.setUseBackgroundBlur(true);
        cOUIPopupListWindow.setDismissTouchOutside(true);
        cOUIPopupListWindow.setOnItemClickListener(new AdapterView.OnItemClickListener((BaseAlbumFragment.j.a) this) { // from class: com.oplus.aiunit.vision.rf0
            public final /* synthetic */ sf0 b;

            {
                this.b = r2;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i3, long j) {
                BaseAdapter baseAdapter;
                COUIPopupListWindow cOUIPopupListWindow2 = COUIPopupListWindow.this;
                Intrinsics.checkNotNullParameter(cOUIPopupListWindow2, "$this_apply");
                sf0 sf0 = this.b;
                Intrinsics.checkNotNullParameter(sf0, "this$0");
                if (cOUIPopupListWindow2.isShowing()) {
                    ArrayList arrayList4 = sf0.f;
                    ArrayList arrayList5 = sf0.g;
                    int i4 = (oz7) CollectionsKt.getOrNull(arrayList5, i3);
                    if (i4 == null) {
                        i4 = 0;
                    }
                    int indexOf = CollectionsKt.indexOf((List<? extends Object>) arrayList4, i4);
                    int i5 = sf0.i;
                    ArrayList arrayList6 = sf0.h;
                    if (indexOf == i5) {
                        if (!arrayList6.contains(Integer.valueOf(indexOf))) {
                            arrayList6.clear();
                            arrayList6.add(Integer.valueOf(indexOf));
                        }
                    } else if (arrayList6.contains(Integer.valueOf(indexOf))) {
                        arrayList6.remove(Integer.valueOf(indexOf));
                        if (arrayList6.isEmpty()) {
                            arrayList6.add(Integer.valueOf(sf0.i));
                        }
                    } else {
                        arrayList6.add(Integer.valueOf(indexOf));
                        if (arrayList6.contains(Integer.valueOf(sf0.i))) {
                            arrayList6.remove(Integer.valueOf(sf0.i));
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    Iterator it = arrayList6.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        if (intValue == 0) {
                            linkedHashSet.add(1);
                        } else if (intValue == 1) {
                            linkedHashSet.add(2);
                        } else if (intValue == 2) {
                            linkedHashSet2.add(2);
                        } else if (intValue == 3) {
                            linkedHashSet2.add(4);
                        } else if (intValue == 4) {
                            linkedHashSet2.add(1);
                        } else if (intValue == 5) {
                            linkedHashSet2.add(3);
                        }
                    }
                    if (!linkedHashSet.isEmpty()) {
                        linkedHashMap.put(DataFilterType$DataFilterProperty.MEDIA_TYPE, CollectionsKt.toSet(linkedHashSet));
                    }
                    if (!linkedHashSet2.isEmpty()) {
                        linkedHashMap.put(DataFilterType$DataFilterProperty.OTHER, CollectionsKt.toSet(linkedHashSet2));
                    }
                    cia cia2 = sf0.c;
                    if (cia2 != null) {
                        cia2.h(linkedHashMap);
                    }
                    sf0.a();
                    sf0.c();
                    cOUIPopupListWindow2.refresh();
                    ListAdapter adapter = cOUIPopupListWindow2.getAdapter();
                    if (adapter instanceof BaseAdapter) {
                        baseAdapter = (BaseAdapter) adapter;
                    } else {
                        baseAdapter = null;
                    }
                    if (baseAdapter != null) {
                        baseAdapter.notifyDataSetChanged();
                    }
                    c9k.a(((oz7) arrayList5.get(i3)).f8280a);
                }
            }
        });
        this.d = cOUIPopupListWindow;
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
        Activity activity2 = this.f9883a;
        if (activity2 == null || (resources7 = activity2.getResources()) == null) {
            strArr = null;
        } else {
            strArr = resources7.getStringArray(i);
        }
        oz7 oz7 = new oz7(R$string.base_media_type_image, R$drawable.menu_ic_sort_picture, R$drawable.menu_ic_sort_picture_selected, 8);
        oz7 oz72 = new oz7(R$string.model_camera_video_name, R$drawable.menu_ic_sort_video, R$drawable.menu_ic_sort_video_selected, 8);
        oz7 oz73 = new oz7(R$string.model_title_olive, R$drawable.menu_ic_sort_olive, R$drawable.menu_ic_sort_olive_selected, 8);
        oz7 oz74 = new oz7(R$string.main_title_screen_shots, R$drawable.menu_ic_sort_screenshots, R$drawable.menu_ic_sort_screenshots_selected, 8);
        oz7 oz75 = new oz7(R$string.base_filters_personal_favorites, R$drawable.menu_ic_sort_favourite, R$drawable.menu_ic_sort_favourite_selected, 8);
        oz7 oz76 = new oz7(R$string.base_filters_has_edited, R$drawable.menu_ic_sort_edited, R$drawable.menu_ic_sort_edited_selected, 8);
        oz7 oz77 = new oz7(R$string.model_title_all_picture, R$drawable.menu_ic_sort_all, R$drawable.menu_ic_sort_all_selected, true);
        if (strArr != null) {
            for (String str7 : strArr) {
                Activity activity3 = this.f9883a;
                if (activity3 == null || (resources6 = activity3.getResources()) == null) {
                    str = null;
                } else {
                    str = resources6.getString(R$string.base_media_type_image);
                }
                if (Intrinsics.areEqual(str7, str)) {
                    arrayList2.add(oz7);
                } else {
                    Activity activity4 = this.f9883a;
                    if (activity4 == null || (resources5 = activity4.getResources()) == null) {
                        str2 = null;
                    } else {
                        str2 = resources5.getString(R$string.model_camera_video_name);
                    }
                    if (Intrinsics.areEqual(str7, str2)) {
                        arrayList2.add(oz72);
                    } else {
                        Activity activity5 = this.f9883a;
                        if (activity5 == null || (resources4 = activity5.getResources()) == null) {
                            str3 = null;
                        } else {
                            str3 = resources4.getString(R$string.model_title_olive);
                        }
                        if (Intrinsics.areEqual(str7, str3)) {
                            arrayList2.add(oz73);
                        } else {
                            Activity activity6 = this.f9883a;
                            if (activity6 == null || (resources3 = activity6.getResources()) == null) {
                                str4 = null;
                            } else {
                                str4 = resources3.getString(R$string.main_title_screen_shots);
                            }
                            if (Intrinsics.areEqual(str7, str4)) {
                                arrayList2.add(oz74);
                            } else {
                                Activity activity7 = this.f9883a;
                                if (activity7 == null || (resources2 = activity7.getResources()) == null) {
                                    str5 = null;
                                } else {
                                    str5 = resources2.getString(R$string.base_filters_personal_favorites);
                                }
                                if (Intrinsics.areEqual(str7, str5)) {
                                    arrayList2.add(oz75);
                                } else {
                                    Activity activity8 = this.f9883a;
                                    if (activity8 == null || (resources = activity8.getResources()) == null) {
                                        str6 = null;
                                    } else {
                                        str6 = resources.getString(R$string.base_filters_has_edited);
                                    }
                                    if (Intrinsics.areEqual(str7, str6)) {
                                        arrayList2.add(oz76);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        arrayList2.add(oz77);
        ArrayList arrayList4 = this.f;
        arrayList4.add(oz7);
        arrayList4.add(oz72);
        arrayList4.add(oz73);
        arrayList4.add(oz74);
        arrayList4.add(oz75);
        arrayList4.add(oz76);
        arrayList4.add(oz77);
        this.i = arrayList4.size() - 1;
        if (!(cia == null || (i2 = cia.i()) == null)) {
            DataFilterType$DataFilterProperty dataFilterType$DataFilterProperty = DataFilterType$DataFilterProperty.MEDIA_TYPE;
            boolean containsKey = i2.containsKey(dataFilterType$DataFilterProperty);
            ArrayList arrayList5 = this.h;
            if (containsKey) {
                Set<Integer> set = i2.get(dataFilterType$DataFilterProperty);
                if (set == null || !set.contains(1)) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z5) {
                    z = false;
                    arrayList5.add(0);
                } else {
                    z = false;
                }
                if (set == null || !set.contains(2)) {
                    z6 = z;
                } else {
                    z6 = true;
                }
                if (z6) {
                    arrayList5.add(1);
                }
            } else {
                z = false;
            }
            DataFilterType$DataFilterProperty dataFilterType$DataFilterProperty2 = DataFilterType$DataFilterProperty.OTHER;
            if (i2.containsKey(dataFilterType$DataFilterProperty2)) {
                Set<Integer> set2 = i2.get(dataFilterType$DataFilterProperty2);
                if (set2 == null || !set2.contains(1)) {
                    z2 = z;
                } else {
                    z2 = true;
                }
                if (z2) {
                    arrayList5.add(4);
                }
                if (set2 == null || !set2.contains(2)) {
                    z3 = z;
                } else {
                    z3 = true;
                }
                if (z3) {
                    arrayList5.add(2);
                }
                if (set2 == null || !set2.contains(3)) {
                    z4 = z;
                } else {
                    z4 = true;
                }
                if (z4) {
                    arrayList5.add(5);
                }
                if (set2 != null && set2.contains(4)) {
                    z = true;
                }
                if (z) {
                    arrayList5.add(3);
                }
            }
        }
        a();
    }

    public final void a() {
        this.j = 6;
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            arrayList.add(Integer.valueOf(this.i));
        }
        if (arrayList.size() > 1) {
            this.j = -1;
        } else {
            int intValue = ((Number) CollectionsKt.first((List<? extends Object>) arrayList)).intValue();
            this.j = intValue;
            if (!(intValue == 0 || intValue == 1 || intValue == 2 || intValue == 3 || intValue == 4 || intValue == 5)) {
                this.j = 6;
            }
        }
        b(this.j);
    }

    public final void c() {
        String str;
        int i;
        Resources resources;
        ArrayList arrayList = this.e;
        arrayList.clear();
        PopupListItem.Builder builder = new PopupListItem.Builder();
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            oz7 oz7 = (oz7) arrayList2.get(i2);
            if (this.g.contains(oz7)) {
                Activity activity = this.f9883a;
                if (activity == null || (resources = activity.getResources()) == null || (str = resources.getString(oz7.f8280a)) == null) {
                    str = "";
                }
                int i3 = 1;
                Drawable drawable = null;
                builder.setTitle(str).setIsEnable(true).setSubMenuItemList(null);
                boolean contains = this.h.contains(Integer.valueOf(i2));
                builder.setIsChecked(contains);
                if (contains) {
                    i = oz7.c;
                } else {
                    i = oz7.b;
                }
                Activity activity2 = this.f9883a;
                if (activity2 != null) {
                    drawable = AppCompatResources.getDrawable(activity2, i);
                }
                builder.setIcon(drawable);
                if (oz7.d) {
                    i3 = 2;
                }
                builder.setGroupId(i3);
                PopupListItem build = builder.build();
                Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                arrayList.add(build);
            }
        }
        COUIPopupListWindow cOUIPopupListWindow = this.d;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.setItemList(arrayList);
        }
    }

    public void b(int i) {
    }
}
