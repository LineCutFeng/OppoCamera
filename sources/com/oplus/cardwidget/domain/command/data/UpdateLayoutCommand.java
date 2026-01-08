package com.oplus.cardwidget.domain.command.data;

import com.oplus.aiunit.vision.nl;
import com.oplus.cardwidget.domain.pack.BaseDataPack;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/oplus/cardwidget/domain/command/data/UpdateLayoutCommand;", "Lcom/oplus/cardwidget/domain/command/data/BaseCardCommand;", "widgetCode", "", BaseDataPack.KEY_LAYOUT_NAME, "layoutData", "", "(Ljava/lang/String;Ljava/lang/String;[B)V", "getLayoutData", "()[B", "getLayoutName", "()Ljava/lang/String;", "getWidgetCode", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class UpdateLayoutCommand extends BaseCardCommand {
    private final byte[] layoutData;
    private final String layoutName;
    private final String widgetCode;

    public UpdateLayoutCommand(String str, String str2, byte[] bArr) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(str2, BaseDataPack.KEY_LAYOUT_NAME);
        this.widgetCode = str;
        this.layoutName = str2;
        this.layoutData = bArr;
        setGenTime(System.currentTimeMillis());
    }

    public static /* synthetic */ UpdateLayoutCommand copy$default(UpdateLayoutCommand updateLayoutCommand, String str, String str2, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateLayoutCommand.widgetCode;
        }
        if ((i & 2) != 0) {
            str2 = updateLayoutCommand.layoutName;
        }
        if ((i & 4) != 0) {
            bArr = updateLayoutCommand.layoutData;
        }
        return updateLayoutCommand.copy(str, str2, bArr);
    }

    public final String component1() {
        return this.widgetCode;
    }

    public final String component2() {
        return this.layoutName;
    }

    public final byte[] component3() {
        return this.layoutData;
    }

    public final UpdateLayoutCommand copy(String str, String str2, byte[] bArr) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(str2, BaseDataPack.KEY_LAYOUT_NAME);
        return new UpdateLayoutCommand(str, str2, bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateLayoutCommand)) {
            return false;
        }
        UpdateLayoutCommand updateLayoutCommand = (UpdateLayoutCommand) obj;
        if (Intrinsics.areEqual(this.widgetCode, updateLayoutCommand.widgetCode) && Intrinsics.areEqual(this.layoutName, updateLayoutCommand.layoutName) && Intrinsics.areEqual(this.layoutData, updateLayoutCommand.layoutData)) {
            return true;
        }
        return false;
    }

    public final byte[] getLayoutData() {
        return this.layoutData;
    }

    public final String getLayoutName() {
        return this.layoutName;
    }

    public final String getWidgetCode() {
        return this.widgetCode;
    }

    public int hashCode() {
        int i;
        int b = nl.b(this.layoutName, this.widgetCode.hashCode() * 31, 31);
        byte[] bArr = this.layoutData;
        if (bArr == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(bArr);
        }
        return b + i;
    }

    public String toString() {
        return "UpdateLayoutCommand(widgetCode=" + this.widgetCode + ", layoutName=" + this.layoutName + ", layoutData=" + Arrays.toString(this.layoutData) + ')';
    }

    public /* synthetic */ UpdateLayoutCommand(String str, String str2, byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : bArr);
    }
}
