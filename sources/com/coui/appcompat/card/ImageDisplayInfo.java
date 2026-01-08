package com.coui.appcompat.card;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseCardInstructionAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0002\u0010\nB'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0002\u0010\u000eR\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/coui/appcompat/card/ImageDisplayInfo;", "Lcom/coui/appcompat/card/BaseDisplayInfo;", "imageResources", "", "", "choices", "", "([Ljava/lang/Integer;[Ljava/lang/String;)V", "animTitles", "", "([Ljava/lang/Integer;Ljava/util/List;)V", "title", "", "summary", "([Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "getImageResources", "()[Ljava/lang/Integer;", "[Ljava/lang/Integer;", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ImageDisplayInfo extends BaseDisplayInfo {
    private final Integer[] imageResources;

    public /* synthetic */ ImageDisplayInfo(Integer[] numArr, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(numArr, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2);
    }

    public final Integer[] getImageResources() {
        return this.imageResources;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDisplayInfo(Integer[] numArr, CharSequence charSequence, CharSequence charSequence2) {
        super(charSequence, charSequence2);
        Intrinsics.checkNotNullParameter(numArr, "imageResources");
        Intrinsics.checkNotNullParameter(charSequence, "title");
        Intrinsics.checkNotNullParameter(charSequence2, "summary");
        this.imageResources = numArr;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public ImageDisplayInfo(Integer[] numArr, String[] strArr) {
        this(numArr, "", "");
        Intrinsics.checkNotNullParameter(numArr, "imageResources");
        Intrinsics.checkNotNullParameter(strArr, "choices");
        setChoices(strArr);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public ImageDisplayInfo(Integer[] numArr, List<String> list) {
        this(numArr, "", "");
        Intrinsics.checkNotNullParameter(numArr, "imageResources");
        Intrinsics.checkNotNullParameter(list, "animTitles");
        getAnimTitles().clear();
        getAnimTitles().addAll(list);
    }
}
