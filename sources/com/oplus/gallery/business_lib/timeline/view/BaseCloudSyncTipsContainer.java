package com.oplus.gallery.business_lib.timeline.view;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.HandlerThread;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.oplus.aiunit.vision.ao1;
import com.oplus.aiunit.vision.bo1;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nnl;
import com.oplus.aiunit.vision.onl;
import com.oplus.aiunit.vision.r67;
import com.oplus.aiunit.vision.yjd;
import com.oplus.aiunit.vision.yn1;
import com.oplus.aiunit.vision.zn1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.business_lib.timeline.view.BaseCloudSyncTipsContainer;
import com.oplus.gallery.business_lib.timeline.view.a;
import com.support.appcompat.R$attr;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: BaseCloudSyncTipsContainer.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002R+\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078F@FX\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR)\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00180 8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/gallery/business_lib/timeline/view/BaseCloudSyncTipsContainer;", "Landroid/widget/FrameLayout;", "", "getLogTag", "", "getTipsTextColor", "getActionTextColor", "", "<set-?>", com.baidu.mapauto.auth.net.a.b, "Lkotlin/properties/ReadWriteProperty;", "d", "()Z", "setInteractionDisabled", "(Z)V", "isInteractionDisabled", "Lcom/oplus/gallery/business_lib/cloudsync/SyncStateInfo;", "b", "Lcom/oplus/gallery/business_lib/cloudsync/SyncStateInfo;", "getCurrentSyncStateInfo", "()Lcom/oplus/gallery/business_lib/cloudsync/SyncStateInfo;", "setCurrentSyncStateInfo", "(Lcom/oplus/gallery/business_lib/cloudsync/SyncStateInfo;)V", "currentSyncStateInfo", "Landroid/view/View;", "c", "Landroid/view/View;", "getSyncContentView", "()Landroid/view/View;", "setSyncContentView", "(Landroid/view/View;)V", "syncContentView", "", "Lkotlin/Lazy;", "getRecycleViewMap", "()Ljava/util/Map;", "recycleViewMap", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseCloudSyncTipsContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCloudSyncTipsContainer.kt\ncom/oplus/gallery/business_lib/timeline/view/BaseCloudSyncTipsContainer\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 NoLineClickSpan.kt\ncom/oplus/gallery/standard_lib/ui/view/NoLineClickSpanKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,304:1\n33#2,3:305\n288#3,2:308\n122#4,14:310\n262#5,2:324\n*S KotlinDebug\n*F\n+ 1 BaseCloudSyncTipsContainer.kt\ncom/oplus/gallery/business_lib/timeline/view/BaseCloudSyncTipsContainer\n*L\n58#1:305,3\n139#1:308,2\n149#1:310,14\n293#1:324,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseCloudSyncTipsContainer extends FrameLayout {
    public static final /* synthetic */ KProperty<Object>[] e = {it1.a(BaseCloudSyncTipsContainer.class, "isInteractionDisabled", "isInteractionDisabled()Z", 0)};

    /* renamed from: a  reason: collision with root package name */
    public final d f13657a;
    public SyncStateInfo b;
    public View c;
    public final Lazy d;

    /* compiled from: BaseCloudSyncTipsContainer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $newValue;
        final /* synthetic */ boolean $oldValue;
        final /* synthetic */ BaseCloudSyncTipsContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, boolean z2, BaseCloudSyncTipsContainer baseCloudSyncTipsContainer) {
            super(0);
            this.$oldValue = z;
            this.$newValue = z2;
            this.this$0 = baseCloudSyncTipsContainer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isInteractionDisabled, oldValue: " + this.$oldValue + ", newValue: " + this.$newValue + " syncStateInfo: " + this.this$0.getCurrentSyncStateInfo();
        }
    }

    /* compiled from: BaseCloudSyncTipsContainer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ BaseCloudSyncTipsContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseCloudSyncTipsContainer baseCloudSyncTipsContainer) {
            super(0);
            this.this$0 = baseCloudSyncTipsContainer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onInterceptTouchEvent, currentSyncStateInfo: " + this.this$0.getCurrentSyncStateInfo();
        }
    }

    /* compiled from: BaseCloudSyncTipsContainer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Map<Boolean, View>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<Boolean, View> invoke() {
            return new LinkedHashMap();
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 BaseCloudSyncTipsContainer.kt\ncom/oplus/gallery/business_lib/timeline/view/BaseCloudSyncTipsContainer\n*L\n1#1,73:1\n59#2,11:74\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseCloudSyncTipsContainer f13658a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Boolean bool, BaseCloudSyncTipsContainer baseCloudSyncTipsContainer) {
            super(bool);
            this.f13658a = baseCloudSyncTipsContainer;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            BaseCloudSyncTipsContainer baseCloudSyncTipsContainer;
            SyncStateInfo currentSyncStateInfo;
            Intrinsics.checkNotNullParameter(kProperty, "property");
            boolean booleanValue = bool2.booleanValue();
            boolean booleanValue2 = bool.booleanValue();
            if ((booleanValue ^ booleanValue2) && (currentSyncStateInfo = (baseCloudSyncTipsContainer = this.f13658a).getCurrentSyncStateInfo()) != null) {
                kg8.c("BaseCloudSyncTipsContainer", 3, new a(booleanValue2, booleanValue, baseCloudSyncTipsContainer));
                if (!(currentSyncStateInfo instanceof r67) && !TextUtils.isEmpty(currentSyncStateInfo.f13551a)) {
                    baseCloudSyncTipsContainer.g(baseCloudSyncTipsContainer.getSyncContentView(), currentSyncStateInfo);
                }
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseCloudSyncTipsContainer(Context context) {
        this(context, null, 0, 14, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getActionTextColor() {
        int i;
        Context context = getContext();
        if (d()) {
            i = R$attr.couiColorDisable;
        } else {
            i = R$attr.couiColorLabelTheme;
        }
        return COUIContextUtil.getAttrColor(context, i);
    }

    private final Map<Boolean, View> getRecycleViewMap() {
        return (Map) this.d.getValue();
    }

    private final int getTipsTextColor() {
        int i;
        Context context = getContext();
        if (d()) {
            i = R$attr.couiColorLabelTertiary;
        } else {
            i = R$attr.couiColorLabelSecondary;
        }
        return COUIContextUtil.getAttrColor(context, i);
    }

    public final View a(SyncStateInfo syncStateInfo) {
        View view;
        COUIDefaultTopTips cOUIDefaultTopTips;
        Intrinsics.checkNotNullParameter(syncStateInfo, "syncStateInfo");
        View remove = getRecycleViewMap().remove(Boolean.valueOf(syncStateInfo.d()));
        if (syncStateInfo.d()) {
            if (remove instanceof COUIDefaultTopTips) {
                cOUIDefaultTopTips = (COUIDefaultTopTips) remove;
            } else {
                cOUIDefaultTopTips = null;
            }
            if (cOUIDefaultTopTips != null) {
                return cOUIDefaultTopTips;
            }
            COUIDefaultTopTips cOUIDefaultTopTips2 = new COUIDefaultTopTips(getContext());
            cOUIDefaultTopTips2.setPositiveButton(null);
            cOUIDefaultTopTips2.setNegativeButton(null);
            cOUIDefaultTopTips2.setFocusable(true);
            return cOUIDefaultTopTips2;
        }
        if (remove instanceof TextView) {
            view = (TextView) remove;
        } else {
            view = null;
        }
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(R$layout.base_timeline_cloudsync_text, (ViewGroup) null);
            Intrinsics.checkNotNull(inflate);
            inflate.setVisibility(0);
            inflate.setFocusable(true);
            view = inflate;
        }
        Intrinsics.checkNotNull(view);
        return view;
    }

    public final Drawable b(SyncStateInfo syncStateInfo) {
        Drawable drawable;
        Lazy<Map<Integer, Drawable>> lazy = SyncStateInfo.f;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(syncStateInfo, "syncStateInfo");
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (syncStateInfo.a() == 0) {
            kg8.c("SyncStateInfo", 3, new nnl(syncStateInfo));
            drawable = null;
        } else {
            Lazy<Map<Integer, Drawable>> lazy2 = SyncStateInfo.f;
            drawable = lazy2.getValue().get(Integer.valueOf(syncStateInfo.a()));
            if (drawable == null) {
                drawable = ResourcesCompat.getDrawable(context.getResources(), syncStateInfo.a(), context.getTheme());
                lazy2.getValue().put(Integer.valueOf(syncStateInfo.a()), drawable);
                kg8.c("SyncStateInfo", 3, new onl(syncStateInfo));
            }
        }
        if (drawable == null) {
            return null;
        }
        if (d()) {
            porterDuffColorFilter = new PorterDuffColorFilter(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorLabelTertiary), PorterDuff.Mode.SRC_IN);
        }
        drawable.setColorFilter(porterDuffColorFilter);
        return drawable;
    }

    public abstract void c();

    public final boolean d() {
        return this.f13657a.getValue(this, e[0]).booleanValue();
    }

    public final void f(View view) {
        Unit unit;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        SyncStateInfo syncStateInfo = this.b;
        if (syncStateInfo != null) {
            boolean d2 = syncStateInfo.d();
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            getRecycleViewMap().put(Boolean.valueOf(d2), view);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("BaseCloudSyncTipsContainer", "recycleView: type is null", null);
        }
    }

    public final void g(View view, SyncStateInfo syncStateInfo) {
        Object obj;
        Intrinsics.checkNotNullParameter(syncStateInfo, "syncStateInfo");
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (syncStateInfo.b.isEmpty()) {
                textView.setText(syncStateInfo.f13551a);
            } else {
                Iterator it = syncStateInfo.b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (!((SyncStateInfo.b) obj).b) {
                        break;
                    }
                }
                SyncStateInfo.b bVar = (SyncStateInfo.b) obj;
                if (bVar != null) {
                    Context context = textView.getContext();
                    int i = R$string.base_cloud_sync_state_text_two_parts;
                    String str = syncStateInfo.f13551a;
                    String str2 = bVar.f13552a;
                    String string = context.getString(i, str, str2);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    int i2 = StringsKt__StringsKt.indexOf$default((CharSequence) string, str2, syncStateInfo.f13551a.length(), false, 4, (Object) null);
                    int length = str2.length() + i2;
                    int i3 = R$color.base_span_text_color;
                    if (i2 < 0 || length < 0 || i2 > length) {
                        kg8.e("TextView", cfi.a("setNoLineClickableSpan: start:", i2, ",end:", length), null);
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                        spannableStringBuilder.setSpan(new bo1(textView.getContext().getColorStateList(i3), textView, bVar), i2, length, 17);
                        textView.setText(spannableStringBuilder);
                        textView.setMovementMethod(new yjd());
                        textView.setHighlightColor(0);
                    }
                    textView.setEnabled(!d());
                } else {
                    textView.setText(syncStateInfo.f13551a);
                }
            }
            textView.setTextColor(getTipsTextColor());
            textView.setCompoundDrawablePadding(textView.getContext().getResources().getDimensionPixelSize(R$dimen.base_timeline_cloud_sync_icon_margin_start));
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(b(syncStateInfo), (Drawable) null, (Drawable) null, (Drawable) null);
            setBackground(null);
        } else if (view instanceof COUIDefaultTopTips) {
            COUIDefaultTopTips cOUIDefaultTopTips = (COUIDefaultTopTips) view;
            cOUIDefaultTopTips.setStartIcon(b(syncStateInfo));
            cOUIDefaultTopTips.setTipsText(syncStateInfo.f13551a);
            cOUIDefaultTopTips.setTipsTextColor(getTipsTextColor());
            View findViewById = cOUIDefaultTopTips.findViewById(R$id.title);
            if (findViewById != null) {
                findViewById.setTextDirection(2);
                findViewById.setTextAlignment(5);
            }
            List mutableList = CollectionsKt.toMutableList((Collection) syncStateInfo.b);
            if (syncStateInfo.b() != null) {
                String str3 = syncStateInfo.e;
                if (str3 == null) {
                    str3 = getContext().getString(R$string.base_cloud_sync_state_ignore);
                    Intrinsics.checkNotNullExpressionValue(str3, "getString(...)");
                }
                mutableList.add(0, new ao1(syncStateInfo, str3));
            }
            cOUIDefaultTopTips.setNegativeButton(null);
            cOUIDefaultTopTips.setPositiveButton(null);
            int size = mutableList.size();
            if (size == 1) {
                SyncStateInfo.b bVar2 = (SyncStateInfo.b) CollectionsKt.getOrNull(mutableList, 0);
                if (bVar2 != null) {
                    cOUIDefaultTopTips.setPositiveButton(bVar2.f13552a);
                    cOUIDefaultTopTips.setPositiveButtonColor(getActionTextColor());
                    cOUIDefaultTopTips.setPositiveButtonListener(new View.OnClickListener(bVar2) { // from class: com.oplus.aiunit.vision.xn1
                        public final /* synthetic */ SyncStateInfo.b b;

                        {
                            this.b = r2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            KProperty<Object>[] kPropertyArr = BaseCloudSyncTipsContainer.e;
                            BaseCloudSyncTipsContainer baseCloudSyncTipsContainer = BaseCloudSyncTipsContainer.this;
                            Intrinsics.checkNotNullParameter(baseCloudSyncTipsContainer, "this$0");
                            SyncStateInfo.b bVar3 = this.b;
                            Intrinsics.checkNotNullParameter(bVar3, "$this_apply");
                            baseCloudSyncTipsContainer.e(true);
                            Lazy<HandlerThread> lazy = a.f;
                            Context context2 = baseCloudSyncTipsContainer.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            a.d.a(bVar3, context2);
                        }
                    });
                }
            } else if (size == 2) {
                SyncStateInfo.b bVar3 = (SyncStateInfo.b) CollectionsKt.getOrNull(mutableList, 0);
                if (bVar3 != null) {
                    cOUIDefaultTopTips.setNegativeButton(bVar3.f13552a);
                    cOUIDefaultTopTips.setNegativeButtonColor(getActionTextColor());
                    cOUIDefaultTopTips.setNegativeButtonListener(new yn1(0, this, bVar3));
                }
                SyncStateInfo.b bVar4 = (SyncStateInfo.b) CollectionsKt.getOrNull(mutableList, 1);
                if (bVar4 != null) {
                    cOUIDefaultTopTips.setPositiveButton(bVar4.f13552a);
                    cOUIDefaultTopTips.setPositiveButtonColor(getActionTextColor());
                    cOUIDefaultTopTips.setPositiveButtonListener(new zn1(0, this, bVar4));
                }
            }
        } else {
            kg8.K(getLogTag(), "setSyncViewContent: view type not supported!", null);
        }
    }

    public final SyncStateInfo getCurrentSyncStateInfo() {
        return this.b;
    }

    public String getLogTag() {
        return "BaseCloudSyncTipsContainer";
    }

    public final View getSyncContentView() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!d()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        kg8.c("BaseCloudSyncTipsContainer", 3, new b(this));
        return true;
    }

    public final void setCurrentSyncStateInfo(SyncStateInfo syncStateInfo) {
        this.b = syncStateInfo;
    }

    public final void setInteractionDisabled(boolean z) {
        this.f13657a.setValue(this, e[0], Boolean.valueOf(z));
    }

    public final void setSyncContentView(View view) {
        this.c = view;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseCloudSyncTipsContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseCloudSyncTipsContainer(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BaseCloudSyncTipsContainer(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseCloudSyncTipsContainer(Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Delegates delegates = Delegates.INSTANCE;
        this.f13657a = new d(Boolean.FALSE, this);
        this.d = LazyKt.lazy(c.INSTANCE);
    }

    public void e(boolean z) {
    }
}
