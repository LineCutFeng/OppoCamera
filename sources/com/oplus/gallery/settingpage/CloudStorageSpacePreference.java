package com.oplus.gallery.settingpage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.R;
import com.coui.appcompat.preference.COUIPreference;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.oplus.aiunit.vision.ref;
import com.oplus.gallery.settingpage.CloudStorageSpacePreference;
import com.oplus.gallery.standard_lib.file.utils.a;
import com.support.appcompat.R$string;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: CloudStorageSpacePreference.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\nB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/settingpage/CloudStorageSpacePreference;", "Lcom/coui/appcompat/preference/COUIPreference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "FunctionType", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CloudStorageSpacePreference extends COUIPreference {

    /* renamed from: a  reason: collision with root package name */
    public int f15392a;
    public long b;
    public long c;
    public FunctionType d;
    public Function1<? super FunctionType, Unit> e;

    /* compiled from: CloudStorageSpacePreference.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/CloudStorageSpacePreference$FunctionType;", "", "(Ljava/lang/String;I)V", "STORAGE_SPACE_UPGRADE", "STORAGE_SPACE_MANAGER", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class FunctionType extends Enum<FunctionType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FunctionType[] $VALUES;
        public static final FunctionType STORAGE_SPACE_UPGRADE = new FunctionType("STORAGE_SPACE_UPGRADE", 0);
        public static final FunctionType STORAGE_SPACE_MANAGER = new FunctionType("STORAGE_SPACE_MANAGER", 1);

        private static final /* synthetic */ FunctionType[] $values() {
            return new FunctionType[]{STORAGE_SPACE_UPGRADE, STORAGE_SPACE_MANAGER};
        }

        static {
            FunctionType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private FunctionType(String str, int i) {
        }

        public static EnumEntries<FunctionType> getEntries() {
            return $ENTRIES;
        }

        public static FunctionType valueOf(String str) {
            return (FunctionType) Enum.valueOf(FunctionType.class, str);
        }

        public static FunctionType[] values() {
            return (FunctionType[]) $VALUES.clone();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CloudStorageSpacePreference(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        View view;
        String str;
        String str2;
        String str3;
        super.onBindViewHolder(preferenceViewHolder);
        if (preferenceViewHolder != null && (view = preferenceViewHolder.itemView) != null) {
            ProgressBar progressBar = (ProgressBar) view.findViewById(R$id.progressBar);
            progressBar.setMax(100);
            progressBar.setProgress(this.f15392a);
            Context context = view.getContext();
            String A = a.A(this.c, context);
            String str4 = "0" + view.getResources().getString(R$string.gigabyteShort);
            long j = this.b;
            if (j == 0 && this.c == 0) {
                str = context.getString(com.oplus.gallery.basebiz.R$string.setting_cloud_storage_space_usage, str4, str4);
            } else {
                int i = com.oplus.gallery.basebiz.R$string.setting_cloud_storage_space_usage;
                Object[] objArr = new Object[2];
                objArr[0] = a.A(j, context);
                Intrinsics.checkNotNull(A);
                if (StringsKt__StringsKt.contains$default(A, ".00", false, 2, (Object) null)) {
                    str3 = StringsKt__StringsJVMKt.replace$default(A, ".00", "", false, 4, (Object) null);
                } else {
                    str3 = StringsKt__StringsJVMKt.replace$default(A, ".0", "", false, 4, (Object) null);
                }
                objArr[1] = str3;
                str = context.getString(i, objArr);
            }
            Intrinsics.checkNotNull(str);
            ((TextView) view.findViewById(R$id.tv_storage_space_usage)).setText(str);
            TextView textView = (TextView) view.findViewById(R$id.tv_upgrade_or_manager);
            COUITextViewCompatUtil.setPressRippleDrawable(textView);
            if (this.d == FunctionType.STORAGE_SPACE_UPGRADE) {
                str2 = context.getString(com.oplus.gallery.basebiz.R$string.setting_cloud_storage_space_upgradle);
            } else {
                str2 = context.getString(com.oplus.gallery.basebiz.R$string.setting_cloud_storage_space_manager);
            }
            textView.setText(str2);
            view.setOnClickListener(new ref(this, 1));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vr3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CloudStorageSpacePreference cloudStorageSpacePreference = CloudStorageSpacePreference.this;
                    Intrinsics.checkNotNullParameter(cloudStorageSpacePreference, "this$0");
                    Function1<? super CloudStorageSpacePreference.FunctionType, Unit> function1 = cloudStorageSpacePreference.e;
                    if (function1 != null) {
                        function1.invoke(cloudStorageSpacePreference.d);
                    }
                }
            });
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CloudStorageSpacePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CloudStorageSpacePreference(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.preferenceStyle : i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CloudStorageSpacePreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = FunctionType.STORAGE_SPACE_UPGRADE;
    }
}
