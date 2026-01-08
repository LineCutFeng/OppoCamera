package com.oplus.gallery.business_lib.ui.menu;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.aiunit.vision.cia;
import com.oplus.aiunit.vision.nln;
import com.oplus.aiunit.vision.oz7;
import com.oplus.gallery.basebiz.widget.AnchorFrameLayout;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import com.oplus.gallery.business_lib.R$drawable;
import com.oplus.gallery.foundation.util.R$id;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterMenuHelper.kt */
@SourceDebugExtension({"SMAP\nFilterMenuHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterMenuHelper.kt\ncom/oplus/gallery/business_lib/ui/menu/FilterMenuHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,462:1\n1#2:463\n262#3,2:464\n262#3,2:466\n262#3,2:468\n262#3,2:470\n1855#4,2:472\n13309#5,2:474\n*S KotlinDebug\n*F\n+ 1 FilterMenuHelper.kt\ncom/oplus/gallery/business_lib/ui/menu/FilterMenuHelper\n*L\n172#1:464,2\n173#1:466,2\n176#1:468,2\n178#1:470,2\n224#1:472,2\n323#1:474,2\n*E\n"})
/* loaded from: classes8.dex */
public class FilterMenuHelper {

    /* renamed from: a  reason: collision with root package name */
    public Activity f13709a;
    public final View b;
    public final BlurButtonWrapperView c;
    public final ImageView d;
    public final cia e;
    public COUIPopupListWindow f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public int k;
    public Function1<? super Boolean, Unit> l;

    /* compiled from: FilterMenuHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0006\u001a\u00020\u0003R\u000e\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/menu/FilterMenuHelper$AlignRule;", "", "rule", "", "(Ljava/lang/String;II)V", "ruleValue", "value", "ALIGN_ANCHOR_LEFT", "ALIGN_ANCHOR_RIGHT", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class AlignRule extends Enum<AlignRule> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AlignRule[] $VALUES;
        public static final AlignRule ALIGN_ANCHOR_LEFT = new AlignRule("ALIGN_ANCHOR_LEFT", 0, 0);
        public static final AlignRule ALIGN_ANCHOR_RIGHT = new AlignRule("ALIGN_ANCHOR_RIGHT", 1, 2);
        private final int ruleValue;

        private static final /* synthetic */ AlignRule[] $values() {
            return new AlignRule[]{ALIGN_ANCHOR_LEFT, ALIGN_ANCHOR_RIGHT};
        }

        static {
            AlignRule[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AlignRule(String str, int i, int i2) {
            this.ruleValue = i2;
        }

        public static EnumEntries<AlignRule> getEntries() {
            return $ENTRIES;
        }

        public static AlignRule valueOf(String str) {
            return (AlignRule) Enum.valueOf(AlignRule.class, str);
        }

        public static AlignRule[] values() {
            return (AlignRule[]) $VALUES.clone();
        }

        public final int value() {
            return this.ruleValue;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0241, code lost:
        if (r1.contains(4) == true) goto L_0x0245;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public FilterMenuHelper(android.app.Activity r17, android.view.View r18, int r19, com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r20, com.oplus.gallery.basebiz.widget.BlurButtonWrapperView r21, android.widget.ImageView r22) {
        /*
        // Method dump skipped, instructions count: 594
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.menu.FilterMenuHelper.<init>(android.app.Activity, android.view.View, int, com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel, com.oplus.gallery.basebiz.widget.BlurButtonWrapperView, android.widget.ImageView):void");
    }

    public final void a() {
        int i;
        ArrayList arrayList = this.j;
        if (arrayList.isEmpty()) {
            arrayList.add(Integer.valueOf(this.k));
        }
        boolean z = true;
        if (arrayList.size() > 1) {
            i = R$drawable.menu_ic_sort_all_highlight;
        } else {
            int intValue = ((Number) CollectionsKt.first((List<? extends Object>) arrayList)).intValue();
            if (intValue == 0) {
                i = R$drawable.menu_ic_sort_picture_highlight;
            } else if (intValue == 1) {
                i = R$drawable.menu_ic_sort_video_highlight;
            } else if (intValue == 2) {
                i = R$drawable.menu_ic_sort_olive_highlight;
            } else if (intValue == 3) {
                i = R$drawable.menu_ic_sort_screenshots_highlight;
            } else if (intValue == 4) {
                i = R$drawable.menu_ic_sort_favourite_highlight;
            } else if (intValue != 5) {
                i = R$drawable.menu_ic_sort_all_highlight;
            } else {
                i = R$drawable.menu_ic_sort_edited_highlight;
            }
        }
        int i2 = 0;
        if (arrayList.size() == 1 && ((Number) CollectionsKt.first((List<? extends Object>) arrayList)).intValue() == this.k) {
            z = false;
        }
        BlurButtonWrapperView blurButtonWrapperView = this.c;
        if (blurButtonWrapperView != null) {
            blurButtonWrapperView.setTag(R$id.tag_is_highlight, Boolean.valueOf(z));
        }
        ImageView imageView = this.d;
        if (!z) {
            if (blurButtonWrapperView != null) {
                blurButtonWrapperView.setVisibility(0);
            }
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        if (blurButtonWrapperView != null) {
            blurButtonWrapperView.setVisibility(8);
        }
        if (imageView != null) {
            imageView.setVisibility(0);
            imageView.setImageResource(i);
            Activity activity = this.f13709a;
            if (activity != null) {
                i2 = Integer.valueOf(COUIContextUtil.getAttrColor(activity, R$attr.couiColorPrimary)).intValue();
            }
            Intrinsics.checkNotNullParameter(imageView, "<this>");
            imageView.setBackgroundColor(i2);
            nln.f(imageView, null);
        }
    }

    public final void c(boolean z, AlignRule alignRule) {
        boolean z2;
        AnchorFrameLayout anchorFrameLayout;
        Activity activity = this.f13709a;
        if (activity != null) {
            boolean z3 = false;
            if (activity.isFinishing() || activity.isDestroyed()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Integer num = null;
            if (z2) {
                activity = null;
            }
            if (activity != null) {
                this.f13709a = activity;
                d();
                Function1<? super Boolean, Unit> function1 = this.l;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                COUIPopupListWindow cOUIPopupListWindow = this.f;
                if (cOUIPopupListWindow != null && cOUIPopupListWindow.isShowing()) {
                    z3 = true;
                }
                if (z3) {
                    COUIPopupListWindow cOUIPopupListWindow2 = this.f;
                    if (cOUIPopupListWindow2 != null) {
                        cOUIPopupListWindow2.refresh();
                        return;
                    }
                    return;
                }
                View view = this.b;
                if (view instanceof AnchorFrameLayout) {
                    anchorFrameLayout = (AnchorFrameLayout) view;
                } else {
                    anchorFrameLayout = null;
                }
                if (anchorFrameLayout != null) {
                    if (alignRule != null) {
                        num = Integer.valueOf(alignRule.value());
                    }
                    anchorFrameLayout.setBarrierType(num);
                    anchorFrameLayout.setPopupMenuRuleEnabled(z);
                }
                COUIPopupListWindow cOUIPopupListWindow3 = this.f;
                if (cOUIPopupListWindow3 != null) {
                    cOUIPopupListWindow3.show(view);
                }
            }
        }
    }

    public final void d() {
        String str;
        int i;
        Resources resources;
        ArrayList arrayList = this.g;
        arrayList.clear();
        PopupListItem.Builder builder = new PopupListItem.Builder();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            oz7 oz7 = (oz7) arrayList2.get(i2);
            if (this.i.contains(oz7)) {
                Activity activity = this.f13709a;
                if (activity == null || (resources = activity.getResources()) == null || (str = resources.getString(oz7.f8280a)) == null) {
                    str = "";
                }
                int i3 = 1;
                Drawable drawable = null;
                builder.setTitle(str).setIsEnable(true).setSubMenuItemList(null);
                boolean contains = this.j.contains(Integer.valueOf(i2));
                builder.setIsChecked(contains);
                if (contains) {
                    i = oz7.c;
                } else {
                    i = oz7.b;
                }
                Activity activity2 = this.f13709a;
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
        COUIPopupListWindow cOUIPopupListWindow = this.f;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.setItemList(arrayList);
        }
    }

    public void b() {
    }
}
