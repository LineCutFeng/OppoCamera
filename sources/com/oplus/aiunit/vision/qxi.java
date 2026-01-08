package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Size;
import androidx.annotation.ArrayRes;
import androidx.annotation.BoolRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntegerRes;
import androidx.annotation.StringRes;
import com.coui.appcompat.cardlist.COUICardListHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: ResourceExt.kt */
@SourceDebugExtension({"SMAP\nResourceExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceExt.kt\ncom/oplus/gallery/foundation/util/ext/ResourceExtKt\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,78:1\n26#2:79\n*S KotlinDebug\n*F\n+ 1 ResourceExt.kt\ncom/oplus/gallery/foundation/util/ext/ResourceExtKt\n*L\n45#1:79\n*E\n"})
/* loaded from: classes9.dex */
public final class qxi implements zfj {
    @JvmStatic
    public static final String d(int i) {
        switch (i) {
            case 1:
                return "video/avc";
            case 2:
                return "video/hevc";
            case 3:
                return "video/mp4v-es";
            case 4:
                return "video/x-vnd.on2.vp8";
            case 5:
                return "video/x-vnd.on2.vp9";
            case 6:
                return "video/x-ms-wmv";
            case 7:
                return "audio/mpeg";
            case 8:
                return "video/mpeg2";
            case 9:
                return "video/x-motion-jpeg";
            default:
                return "UNKNOWN";
        }
    }

    public static final boolean e(@BoolRes int i, Context context) {
        Object obj;
        Boolean bool;
        Resources resources;
        Boolean bool2 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null || (resources = context.getResources()) == null) {
                bool = null;
            } else {
                bool = Boolean.valueOf(resources.getBoolean(i));
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.o("ResourceExt", "getBooleanSafe: ", r4);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bool2 = obj;
        }
        Boolean bool3 = bool2;
        if (bool3 != null) {
            return bool3.booleanValue();
        }
        return false;
    }

    public static final Drawable f(@DrawableRes int i, Context context) {
        Object obj;
        Drawable drawable;
        Resources resources;
        Drawable drawable2 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null || (resources = context.getResources()) == null) {
                drawable = null;
            } else {
                drawable = resources.getDrawable(i);
            }
            obj = Result.m99constructorimpl(drawable);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.o("ResourceExt", "getDrawableSafe: ", r4);
        }
        if (!Result.m105isFailureimpl(obj)) {
            drawable2 = obj;
        }
        return drawable2;
    }

    public static final int g(@IntegerRes int i, Context context) {
        Object obj;
        Integer num;
        Resources resources;
        Integer num2 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null || (resources = context.getResources()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(resources.getInteger(i));
            }
            obj = Result.m99constructorimpl(num);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.o("ResourceExt", "getIntSafe: ", r4);
        }
        if (!Result.m105isFailureimpl(obj)) {
            num2 = obj;
        }
        Integer num3 = num2;
        if (num3 != null) {
            return num3.intValue();
        }
        return 0;
    }

    @JvmStatic
    public static final Size h(int i, int i2, int i3) {
        if (i % 180 == 0) {
            return new Size(i2, i3);
        }
        return new Size(i3, i2);
    }

    public static final String[] i(@ArrayRes int i, Context context) {
        Object obj;
        String[] strArr;
        Resources resources;
        String[] strArr2 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null || (resources = context.getResources()) == null) {
                strArr = null;
            } else {
                strArr = resources.getStringArray(i);
            }
            obj = Result.m99constructorimpl(strArr);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.o("ResourceExt", "getStringArraySafe: ", r4);
        }
        if (!Result.m105isFailureimpl(obj)) {
            strArr2 = obj;
        }
        String[] strArr3 = strArr2;
        if (strArr3 == null) {
            return new String[0];
        }
        return strArr3;
    }

    public static final String j(@StringRes int i, Context context) {
        Object obj;
        String str;
        Resources resources;
        String str2 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null || (resources = context.getResources()) == null) {
                str = null;
            } else {
                str = resources.getString(i);
            }
            obj = Result.m99constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.o("ResourceExt", "getStringSafe: ", r4);
        }
        if (!Result.m105isFailureimpl(obj)) {
            str2 = obj;
        }
        String str3 = str2;
        if (str3 == null) {
            return "";
        }
        return str3;
    }

    public static final boolean k(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException("empty range: maximum " + i3 + " is less than minimum " + i2 + FilenameUtils.EXTENSION_SEPARATOR);
        } else if (i >= i2 && i <= i3) {
            return true;
        } else {
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.zfj
    public int a() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.zfj
    public int b(int i, int i2) {
        return COUICardListHelper.getPositionInGroup(i, i2);
    }

    @Override // com.oplus.aiunit.vision.zfj
    public boolean c(int i, int i2) {
        if (i2 != i - 1) {
            return true;
        }
        return false;
    }
}
