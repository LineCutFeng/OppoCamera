package com.oplus.gallery.addon.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.heytap.addon.widget.OplusResolverDialogViewPager;
import com.heytap.addon.widget.OplusResolverPagerAdapter;
import com.heytap.addon.widget.OplusViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResolverDialogViewPagerWrapper.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/addon/widget/ResolverDialogViewPagerWrapper;", "Lcom/heytap/addon/widget/OplusResolverDialogViewPager;", "Lcom/heytap/addon/widget/OplusResolverPagerAdapter;", "adapter", "", "setPagerAdapter", "Lcom/oplus/gallery/addon/widget/ResolverDialogViewPagerWrapper$a;", "pageChangeListener", "setOnPageChangeListener", "", "dotIndexFirst", "setCurrentItem", "", "disable", "setDisableTouchEvent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", com.baidu.mapauto.auth.net.a.b, "b", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ResolverDialogViewPagerWrapper extends OplusResolverDialogViewPager {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f13307a = 0;

    /* compiled from: ResolverDialogViewPagerWrapper.kt */
    /* loaded from: classes6.dex */
    public interface a {
    }

    /* compiled from: ResolverDialogViewPagerWrapper.kt */
    /* loaded from: classes6.dex */
    public final class b implements OplusViewPager.OnPageChangeListener {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // com.heytap.addon.widget.OplusViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
            int i2 = ResolverDialogViewPagerWrapper.f13307a;
            ResolverDialogViewPagerWrapper.this.getClass();
        }

        @Override // com.heytap.addon.widget.OplusViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
            int i3 = ResolverDialogViewPagerWrapper.f13307a;
            ResolverDialogViewPagerWrapper.this.getClass();
        }

        @Override // com.heytap.addon.widget.OplusViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            int i2 = ResolverDialogViewPagerWrapper.f13307a;
            ResolverDialogViewPagerWrapper.this.getClass();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ResolverDialogViewPagerWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrRes");
    }

    @Override // com.heytap.addon.widget.OplusResolverDialogViewPager
    public final boolean performInnerHapticFeedback(int i) {
        return super.performInnerHapticFeedback(i);
    }

    @Override // com.heytap.addon.widget.OplusResolverDialogViewPager
    public void setCurrentItem(int i) {
        super.setCurrentItem(i);
    }

    @Override // com.heytap.addon.widget.OplusResolverDialogViewPager
    public void setDisableTouchEvent(boolean z) {
        super.setDisableTouchEvent(z);
    }

    public final void setOnPageChangeListener(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "pageChangeListener");
        setOnPageChangeListener(new b());
    }

    public final void setPagerAdapter(OplusResolverPagerAdapter oplusResolverPagerAdapter) {
        Intrinsics.checkNotNullParameter(oplusResolverPagerAdapter, "adapter");
        setAdapter(oplusResolverPagerAdapter);
    }
}
