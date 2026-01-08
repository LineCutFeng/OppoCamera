package com.oplus.gallery.cloudsyncpage.gcloud;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.R;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.preference.COUIPreference;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.coui.appcompat.statelistutil.COUIStateListUtil;
import com.oplus.aiunit.vision.yo3;
import com.oplus.gallery.cloudsyncpage.R$id;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StorageSpacePreference.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\nB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/cloudsyncpage/gcloud/StorageSpacePreference;", "Lcom/coui/appcompat/preference/COUIPreference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", com.baidu.mapauto.auth.net.a.b, "cloudsyncpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStorageSpacePreference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StorageSpacePreference.kt\ncom/oplus/gallery/cloudsyncpage/gcloud/StorageSpacePreference\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n262#2,2:116\n262#2,2:118\n1855#3,2:120\n*S KotlinDebug\n*F\n+ 1 StorageSpacePreference.kt\ncom/oplus/gallery/cloudsyncpage/gcloud/StorageSpacePreference\n*L\n51#1:116,2\n55#1:118,2\n62#1:120,2\n*E\n"})
/* loaded from: classes8.dex */
public final class StorageSpacePreference extends COUIPreference {

    /* renamed from: a  reason: collision with root package name */
    public a f13755a;
    public String b;
    public String c;
    public int d;
    public int e;
    public String f;
    public final ArrayList g;

    /* compiled from: StorageSpacePreference.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes8.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a NORMAL = new a("NORMAL", 0);
        public static final a ERROR = new a("ERROR", 1);

        private static final /* synthetic */ a[] $values() {
            return new a[]{NORMAL, ERROR};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StorageSpacePreference(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        COUICardListSelectedItemLayout cOUICardListSelectedItemLayout;
        boolean z;
        int i;
        boolean z2;
        Intrinsics.checkNotNullParameter(preferenceViewHolder, "viewHolder");
        super.onBindViewHolder(preferenceViewHolder);
        View view = preferenceViewHolder.itemView;
        if (view instanceof COUICardListSelectedItemLayout) {
            cOUICardListSelectedItemLayout = (COUICardListSelectedItemLayout) view;
        } else {
            cOUICardListSelectedItemLayout = null;
        }
        int i2 = 0;
        if (cOUICardListSelectedItemLayout != null) {
            cOUICardListSelectedItemLayout.setBackgroundAnimationEnabled(false);
        }
        View findViewById = preferenceViewHolder.itemView.findViewById(R$id.detail_normal);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        if (this.f13755a == a.NORMAL) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        findViewById.setVisibility(i);
        TextView textView = (TextView) preferenceViewHolder.itemView.findViewById(R$id.percentage);
        if (textView != null) {
            textView.setText(this.b);
        }
        TextView textView2 = (TextView) preferenceViewHolder.itemView.findViewById(R$id.usage);
        if (textView2 != null) {
            textView2.setText(this.c);
        }
        TextView textView3 = (TextView) preferenceViewHolder.itemView.findViewById(R$id.detail_error);
        if (textView3 != null) {
            if (this.f13755a == a.ERROR) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                i2 = 8;
            }
            textView3.setVisibility(i2);
            textView3.setText(this.f);
        }
        COUIHorizontalProgressBar cOUIHorizontalProgressBar = (COUIHorizontalProgressBar) preferenceViewHolder.itemView.findViewById(R$id.progress);
        if (cOUIHorizontalProgressBar != null) {
            cOUIHorizontalProgressBar.setProgress(this.d);
            int i3 = this.e;
            cOUIHorizontalProgressBar.setProgressColor(COUIStateListUtil.createColorStateList(i3, i3));
        }
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            int intValue = ((Number) pair.component1()).intValue();
            Function0 function0 = (Function0) pair.component2();
            COUIButton cOUIButton = (COUIButton) preferenceViewHolder.itemView.findViewById(intValue);
            if (cOUIButton != null) {
                cOUIButton.setOnClickListener(new yo3(function0, 1));
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StorageSpacePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ StorageSpacePreference(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.preferenceStyle : i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StorageSpacePreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13755a = a.NORMAL;
        this.g = new ArrayList();
    }
}
