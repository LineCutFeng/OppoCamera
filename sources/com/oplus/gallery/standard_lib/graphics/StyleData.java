package com.oplus.gallery.standard_lib.graphics;

import android.graphics.drawable.Drawable;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StyleData.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u00132\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004:\u0001\u0014B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010\u0005\u001a\u00020\u0000J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\fJ\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u000eJ\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/standard_lib/graphics/StyleData;", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "copy", "key", "", IndexProtocol.CONFIG_DFT_VAL, CloudAcrossProcDataProvider.METHOD_GET_INT, "", "getFloat", "", CloudAcrossProcDataProvider.METHOD_GET_BOOLEAN, "Landroid/graphics/drawable/Drawable;", "getDrawable", "getStyleData", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class StyleData extends HashMap<String, Object> {
    public static final a Companion = new a();
    public static final String KEY_SUB_STYLE;
    public static final String KEY_THUMB_BACKGROUND;
    public static final String KEY_THUMB_BACKGROUND_DEFAULT;
    public static final String KEY_THUMB_BACKGROUND_PAINT_COLOR;
    public static final String KEY_THUMB_LAYOUT_APPLY_BOTTOM_LEFT_CORNER_RADIUS;
    public static final String KEY_THUMB_LAYOUT_APPLY_BOTTOM_RIGHT_CORNER_RADIUS;
    public static final String KEY_THUMB_LAYOUT_APPLY_TOP_LEFT_CORNER_RADIUS;
    public static final String KEY_THUMB_LAYOUT_APPLY_TOP_RIGHT_CORNER_RADIUS;
    public static final String KEY_THUMB_LAYOUT_BOTTOM_COVER_PAINT_COLOR;
    public static final String KEY_THUMB_LAYOUT_COLUMN_COUNT;
    public static final String KEY_THUMB_LAYOUT_CORNER_RADIUS;
    public static final String KEY_THUMB_LAYOUT_GAP_BETWEEN_CHILD;
    public static final String KEY_THUMB_LAYOUT_HORIZONTAL_GAP_BETWEEN_CHILD;
    public static final String KEY_THUMB_LAYOUT_PADDING_BORDER;
    public static final String KEY_THUMB_LAYOUT_ROW_COUNT;
    public static final String KEY_THUMB_LAYOUT_STYLE;
    public static final String KEY_THUMB_LAYOUT_VERTICAL_GAP_BETWEEN_CHILD;
    public static final String KEY_THUMB_NEED_GAINMAP;
    public static final String KEY_THUMB_SCALE_TYPE;
    public static final String KEY_THUMB_SIZE_HEIGHT;
    public static final String KEY_THUMB_SIZE_TYPE;
    public static final String KEY_THUMB_SIZE_WIDTH;
    public static final String KEY_THUMB_STROKE_PAINT_COLOR;
    public static final String KEY_THUMB_STROKE_WIDTH;
    public static final int STYLE_CIRCLE;
    public static final int STYLE_ROUND;

    /* compiled from: StyleData.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    public static /* synthetic */ boolean getBoolean$default(StyleData styleData, String str, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            return styleData.getBoolean(str, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBoolean");
    }

    public static /* synthetic */ Drawable getDrawable$default(StyleData styleData, String str, Drawable drawable, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                drawable = null;
            }
            return styleData.getDrawable(str, drawable);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDrawable");
    }

    public static /* synthetic */ float getFloat$default(StyleData styleData, String str, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            return styleData.getFloat(str, f);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFloat");
    }

    public static /* synthetic */ int getInt$default(StyleData styleData, String str, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return styleData.getInt(str, i);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInt");
    }

    public static /* synthetic */ StyleData getStyleData$default(StyleData styleData, String str, StyleData styleData2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                styleData2 = null;
            }
            return styleData.getStyleData(str, styleData2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStyleData");
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    public final StyleData copy() {
        StyleData styleData = new StyleData();
        styleData.putAll(this);
        return styleData;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return getEntries();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public final boolean getBoolean(String str, boolean z) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = get((Object) str);
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return z;
    }

    public final Drawable getDrawable(String str, Drawable drawable) {
        Drawable drawable2;
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = get((Object) str);
        if (obj instanceof Drawable) {
            drawable2 = (Drawable) obj;
        } else {
            drawable2 = null;
        }
        if (drawable2 == null) {
            return drawable;
        }
        return drawable2;
    }

    public /* bridge */ Set<Map.Entry<String, Object>> getEntries() {
        return super.entrySet();
    }

    public final float getFloat(String str, float f) {
        Float f2;
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = get((Object) str);
        if (obj instanceof Float) {
            f2 = (Float) obj;
        } else {
            f2 = null;
        }
        if (f2 != null) {
            return f2.floatValue();
        }
        return f;
    }

    public final int getInt(String str, int i) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = get((Object) str);
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return i;
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, obj2);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public final StyleData getStyleData(String str, StyleData styleData) {
        StyleData styleData2;
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = get((Object) str);
        if (obj instanceof StyleData) {
            styleData2 = (StyleData) obj;
        } else {
            styleData2 = null;
        }
        if (styleData2 == null) {
            return styleData;
        }
        return styleData2;
    }

    public /* bridge */ Collection<Object> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ Object get(String str) {
        return super.get((Object) str);
    }

    public /* bridge */ Object getOrDefault(String str, Object obj) {
        return super.getOrDefault((Object) str, (String) obj);
    }

    public /* bridge */ Object remove(String str) {
        return super.remove((Object) str);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && obj2 != null) {
            return remove((String) obj, obj2);
        }
        return false;
    }

    public /* bridge */ boolean remove(String str, Object obj) {
        return super.remove((Object) str, obj);
    }
}
