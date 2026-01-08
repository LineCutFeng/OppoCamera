package com.coui.appcompat.springchain;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.coui.appcompat.springchain.api.IChainItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUIGridSpringChainItem.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bB+\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0002\u0010\rJ\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\nH\u0016J\u0018\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH\u0016J\u0010\u0010+\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020%2\u0006\u0010-\u001a\u00020.H\u0016R\u001a\u0010\u000e\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u000e\u0010\u001c\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u001fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00060"}, d2 = {"Lcom/coui/appcompat/springchain/COUIGridSpringChainItem;", "Landroid/widget/FrameLayout;", "Lcom/coui/appcompat/springchain/api/IChainItem;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "itemHeight", "getItemHeight", "()I", "setItemHeight", "(I)V", "itemWidth", "getItemWidth", "setItemWidth", "itemX", "getItemX", "setItemX", "itemY", "getItemY", "setItemY", "proxyView", "Landroid/view/View;", "skipSpringChainCalc", "", "getSkipSpringChainCalc", "()Z", "setSkipSpringChainCalc", "(Z)V", "setItemSize", "", "width", "height", "setItemXY", "x", "y", "setProxyView", "updateSpringX", "f", "", "updateSpringY", "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public class COUIGridSpringChainItem extends FrameLayout implements IChainItem {
    private int itemX;
    private int itemY;
    private boolean skipSpringChainCalc;
    private int itemWidth = 1;
    private int itemHeight = 1;
    private View proxyView = this;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUIGridSpringChainItem(Context context) {
        super(context);
        Intrinsics.checkNotNull(context);
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public int getItemHeight() {
        return this.itemHeight;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public int getItemWidth() {
        return this.itemWidth;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public int getItemX() {
        return this.itemX;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public int getItemY() {
        return this.itemY;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public boolean getSkipSpringChainCalc() {
        return this.skipSpringChainCalc;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setItemHeight(int i) {
        this.itemHeight = i;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setItemSize(int i, int i2) {
        setItemWidth(i);
        setItemHeight(i2);
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setItemWidth(int i) {
        this.itemWidth = i;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setItemX(int i) {
        this.itemX = i;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setItemXY(int i, int i2) {
        setItemX(i);
        setItemY(i2);
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setItemY(int i) {
        this.itemY = i;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setProxyView(View view) {
        Intrinsics.checkNotNullParameter(view, "proxyView");
        this.proxyView = view;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void setSkipSpringChainCalc(boolean z) {
        this.skipSpringChainCalc = z;
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void updateSpringX(float f) {
        setTranslationX(f);
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void updateSpringY(float f) {
        setTranslationY(f);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUIGridSpringChainItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUIGridSpringChainItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNull(context);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUIGridSpringChainItem(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNull(context);
    }
}
