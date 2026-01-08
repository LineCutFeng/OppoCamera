package com.coui.appcompat.springchain;

import android.view.View;
import com.coui.appcompat.springchain.api.IChainItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUIChainItem.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\u0018\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0016J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$H\u0016R\u001a\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/coui/appcompat/springchain/COUIChainItem;", "Lcom/coui/appcompat/springchain/api/IChainItem;", "proxyView", "Landroid/view/View;", "itemX", "", "itemY", "itemWidth", "itemHeight", "skipSpringChainCalc", "", "(Landroid/view/View;IIIIZ)V", "getItemHeight", "()I", "setItemHeight", "(I)V", "getItemWidth", "setItemWidth", "getItemX", "setItemX", "getItemY", "setItemY", "getSkipSpringChainCalc", "()Z", "setSkipSpringChainCalc", "(Z)V", "setItemSize", "", "width", "height", "setItemXY", "x", "y", "setProxyView", "updateSpringX", "f", "", "updateSpringY", "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class COUIChainItem implements IChainItem {
    private int itemHeight;
    private int itemWidth;
    private int itemX;
    private int itemY;
    private View proxyView;
    private boolean skipSpringChainCalc;

    public COUIChainItem(View view, int i, int i2, int i3, int i4, boolean z) {
        this.proxyView = view;
        this.itemX = i;
        this.itemY = i2;
        this.itemWidth = i3;
        this.itemHeight = i4;
        this.skipSpringChainCalc = z;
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
        View view = this.proxyView;
        if (view != null) {
            view.setTranslationX(f);
        }
    }

    @Override // com.coui.appcompat.springchain.api.IChainItem
    public void updateSpringY(float f) {
        View view = this.proxyView;
        if (view != null) {
            view.setTranslationY(f);
        }
    }

    public /* synthetic */ COUIChainItem(View view, int i, int i2, int i3, int i4, boolean z, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, (i5 & 2) != 0 ? 0 : i, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? 1 : i3, (i5 & 16) == 0 ? i4 : 1, (i5 & 32) == 0 ? z : false);
    }
}
