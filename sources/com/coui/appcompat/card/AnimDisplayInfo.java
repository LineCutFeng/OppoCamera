package com.coui.appcompat.card;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseCardInstructionAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0002\u0010\bB)\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fB#\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\u0010\u000eB#\b\u0016\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\u0010\u0010B)\b\u0016\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\u0011B-\b\u0016\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0002\u0010\u0012B\u0019\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\u0013R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/coui/appcompat/card/AnimDisplayInfo;", "Lcom/coui/appcompat/card/BaseDisplayInfo;", "animResources", "", "", "choices", "", "selectedIndex", "([Ljava/lang/Integer;[Ljava/lang/String;I)V", "title", "", "summary", "([Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "animTitles", "([Ljava/lang/Integer;[Ljava/lang/String;)V", "animAssets", "([Ljava/lang/String;[Ljava/lang/String;)V", "([Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "([Ljava/lang/String;[Ljava/lang/String;I)V", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "", "getAnimAssets", "()Ljava/util/List;", "getAnimResources", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AnimDisplayInfo extends BaseDisplayInfo {
    private final List<String> animAssets;
    private final List<Integer> animResources;

    public AnimDisplayInfo() {
        this(null, null, 3, null);
    }

    public final List<String> getAnimAssets() {
        return this.animAssets;
    }

    public final List<Integer> getAnimResources() {
        return this.animResources;
    }

    public /* synthetic */ AnimDisplayInfo(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AnimDisplayInfo(CharSequence charSequence, CharSequence charSequence2) {
        super(charSequence, charSequence2);
        Intrinsics.checkNotNullParameter(charSequence, "title");
        Intrinsics.checkNotNullParameter(charSequence2, "summary");
        this.animResources = new ArrayList();
        this.animAssets = new ArrayList();
    }

    public /* synthetic */ AnimDisplayInfo(Integer[] numArr, String[] strArr, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(numArr, strArr, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AnimDisplayInfo(Integer[] numArr, String[] strArr, int i) {
        this("", "");
        Intrinsics.checkNotNullParameter(numArr, "animResources");
        Intrinsics.checkNotNullParameter(strArr, "choices");
        this.animResources.clear();
        CollectionsKt.addAll(this.animResources, numArr);
        setChoices(strArr);
        setSelectedIndex(i);
    }

    public /* synthetic */ AnimDisplayInfo(Integer[] numArr, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(numArr, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AnimDisplayInfo(Integer[] numArr, CharSequence charSequence, CharSequence charSequence2) {
        this(charSequence, charSequence2);
        Intrinsics.checkNotNullParameter(numArr, "animResources");
        Intrinsics.checkNotNullParameter(charSequence, "title");
        Intrinsics.checkNotNullParameter(charSequence2, "summary");
        this.animResources.clear();
        CollectionsKt.addAll(this.animResources, numArr);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AnimDisplayInfo(Integer[] numArr, String[] strArr) {
        this("", "");
        Intrinsics.checkNotNullParameter(numArr, "animResources");
        Intrinsics.checkNotNullParameter(strArr, "animTitles");
        this.animResources.clear();
        CollectionsKt.addAll(this.animResources, numArr);
        getAnimTitles().clear();
        CollectionsKt.addAll(getAnimTitles(), strArr);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AnimDisplayInfo(String[] strArr, String[] strArr2) {
        this("", "");
        Intrinsics.checkNotNullParameter(strArr, "animAssets");
        Intrinsics.checkNotNullParameter(strArr2, "animTitles");
        this.animAssets.clear();
        CollectionsKt.addAll(this.animAssets, strArr);
        getAnimTitles().clear();
        CollectionsKt.addAll(getAnimTitles(), strArr2);
    }

    public /* synthetic */ AnimDisplayInfo(String[] strArr, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AnimDisplayInfo(String[] strArr, CharSequence charSequence, CharSequence charSequence2) {
        this(charSequence, charSequence2);
        Intrinsics.checkNotNullParameter(strArr, "animAssets");
        Intrinsics.checkNotNullParameter(charSequence, "title");
        Intrinsics.checkNotNullParameter(charSequence2, "summary");
        this.animAssets.clear();
        CollectionsKt.addAll(this.animAssets, strArr);
    }

    public /* synthetic */ AnimDisplayInfo(String[] strArr, String[] strArr2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr, strArr2, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AnimDisplayInfo(String[] strArr, String[] strArr2, int i) {
        this("", "");
        Intrinsics.checkNotNullParameter(strArr, "animAssets");
        Intrinsics.checkNotNullParameter(strArr2, "choices");
        this.animAssets.clear();
        CollectionsKt.addAll(this.animAssets, strArr);
        setChoices(strArr2);
        setSelectedIndex(i);
    }
}
