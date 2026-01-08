package com.oplus.dmp.sdk.aiask.data;

import android.content.Intent;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.y8b;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsReference.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/SettingsReference;", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", SearchProtocol.DOC_ID_FIELD_NAME, "", Constants.MessagerConstants.INTENT_KEY, "Landroid/content/Intent;", "icon", "dataTitle", "", "breadCrumbs", "(ILandroid/content/Intent;ILjava/lang/String;Ljava/lang/String;)V", "getBreadCrumbs", "()Ljava/lang/String;", "getDataTitle", "getDocID", "()I", "getIcon", "getIntent", "()Landroid/content/Intent;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SettingsReference extends Reference {
    private final String breadCrumbs;
    private final String dataTitle;
    private final int docID;
    private final int icon;
    private final Intent intent;

    public /* synthetic */ SettingsReference(int i, Intent intent, int i2, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? null : intent, i2, str, str2);
    }

    public static /* synthetic */ SettingsReference copy$default(SettingsReference settingsReference, int i, Intent intent, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = settingsReference.docID;
        }
        if ((i3 & 2) != 0) {
            intent = settingsReference.intent;
        }
        if ((i3 & 4) != 0) {
            i2 = settingsReference.icon;
        }
        if ((i3 & 8) != 0) {
            str = settingsReference.dataTitle;
        }
        if ((i3 & 16) != 0) {
            str2 = settingsReference.breadCrumbs;
        }
        return settingsReference.copy(i, intent, i2, str, str2);
    }

    public final int component1() {
        return this.docID;
    }

    public final Intent component2() {
        return this.intent;
    }

    public final int component3() {
        return this.icon;
    }

    public final String component4() {
        return this.dataTitle;
    }

    public final String component5() {
        return this.breadCrumbs;
    }

    public final SettingsReference copy(int i, Intent intent, int i2, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "dataTitle");
        Intrinsics.checkNotNullParameter(str2, "breadCrumbs");
        return new SettingsReference(i, intent, i2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SettingsReference)) {
            return false;
        }
        SettingsReference settingsReference = (SettingsReference) obj;
        if (this.docID == settingsReference.docID && Intrinsics.areEqual(this.intent, settingsReference.intent) && this.icon == settingsReference.icon && Intrinsics.areEqual(this.dataTitle, settingsReference.dataTitle) && Intrinsics.areEqual(this.breadCrumbs, settingsReference.breadCrumbs)) {
            return true;
        }
        return false;
    }

    public final String getBreadCrumbs() {
        return this.breadCrumbs;
    }

    public final String getDataTitle() {
        return this.dataTitle;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.Reference
    public int getDocID() {
        return this.docID;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final Intent getIntent() {
        return this.intent;
    }

    public int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.docID) * 31;
        Intent intent = this.intent;
        if (intent == null) {
            i = 0;
        } else {
            i = intent.hashCode();
        }
        return this.breadCrumbs.hashCode() + nl.b(this.dataTitle, l65.a(this.icon, (hashCode + i) * 31, 31), 31);
    }

    public String toString() {
        int i = this.docID;
        Intent intent = this.intent;
        int i2 = this.icon;
        String str = this.dataTitle;
        String str2 = this.breadCrumbs;
        StringBuilder sb = new StringBuilder("SettingsReference(docID=");
        sb.append(i);
        sb.append(", intent=");
        sb.append(intent);
        sb.append(", icon=");
        y8b.a(sb, i2, ", dataTitle=", str, ", breadCrumbs=");
        return vdo.a(sb, str2, ")");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsReference(int i, Intent intent, int i2, String str, String str2) {
        super(QueryScope.SETTINGS, i, null, 4, null);
        Intrinsics.checkNotNullParameter(str, "dataTitle");
        Intrinsics.checkNotNullParameter(str2, "breadCrumbs");
        this.docID = i;
        this.intent = intent;
        this.icon = i2;
        this.dataTitle = str;
        this.breadCrumbs = str2;
    }
}
