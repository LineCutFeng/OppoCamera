package com.oplus.gallery.framework.abilities.watermark.masterstyle;

import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.q15;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: WatermarkBitmap.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\b\u0012\u0018\u0000 l2\u00020\u0001:\u0003lmnB\u0005¢\u0006\u0002\u0010\u0002J\f\u0010[\u001a\b\u0012\u0004\u0012\u00020%0\\J$\u0010[\u001a\u00020]2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020%0\\2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020%0\\H\u0002J\u0010\u0010`\u001a\u0004\u0018\u00010%2\u0006\u0010a\u001a\u00020\u001eJ \u0010b\u001a\u0004\u0018\u00010%2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00042\u0006\u0010a\u001a\u00020\u001eH\u0002J$\u0010c\u001a\u00020]2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020%0\\2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\\H\u0002J\f\u0010e\u001a\b\u0012\u0004\u0012\u00020%0\\J.\u0010f\u001a\u00020]2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020%0\\2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\\2\b\u0010g\u001a\u0004\u0018\u00010\u000bH\u0002J\u0016\u0010h\u001a\b\u0012\u0004\u0012\u00020%0\\2\b\u0010g\u001a\u0004\u0018\u00010\u000bJ\f\u0010i\u001a\b\u0012\u0004\u0012\u00020%0\\J\u0006\u0010j\u001a\u000205J\b\u0010k\u001a\u00020\u000bH\u0016R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\tR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\tR \u0010\u001d\u001a\u00020\u001eX\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001f\u0010\u0002\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010$\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR$\u0010(\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0016\n\u0002\u0010.\u0012\u0004\b)\u0010\u0002\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010/\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u000205X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010:\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0016\n\u0002\u0010.\u0012\u0004\b;\u0010\u0002\u001a\u0004\b<\u0010+\"\u0004\b=\u0010-R\u001e\u0010>\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b?\u0010+\"\u0004\b@\u0010-R\u001a\u0010A\u001a\u000205X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00107\"\u0004\bC\u00109R \u0010D\u001a\u00020\u001eX\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bE\u0010\u0002\u001a\u0004\bF\u0010!\"\u0004\bG\u0010#R \u0010H\u001a\b\u0018\u00010IR\u00020\u0000X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010N\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0016\n\u0002\u0010.\u0012\u0004\bO\u0010\u0002\u001a\u0004\bP\u0010+\"\u0004\bQ\u0010-R\u001a\u0010R\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u00101\"\u0004\bT\u00103R\u001e\u0010U\u001a\u0004\u0018\u000105X\u000e¢\u0006\u0010\n\u0002\u0010Z\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006o"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap;", "", "()V", MasterWatermarkJsonReader.ElementPaintChild.COLOR_POSITION, "", "", "getColorPositions", "()Ljava/util/List;", "setColorPositions", "(Ljava/util/List;)V", "colors", "", "getColors", "setColors", WatermarkMasterStyleKt.COLORS_NORMAL_GAMUT, "getColorsNormal", "setColorsNormal", WatermarkMasterStyleKt.COLORS_P3_GAMUT, "getColorsP3", "setColorsP3", MasterWatermarkJsonReader.BitmapChild.COMPOSITE, "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap$Composite;", "getComposite", "()Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap$Composite;", "setComposite", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap$Composite;)V", MasterWatermarkJsonReader.ElementPaintChild.COORDINATE_ARRAY, "getCoordinateArray", "setCoordinateArray", MasterWatermarkJsonReader.BitmapChild.DIRECTION, "", "getDirection$annotations", "getDirection", "()I", "setDirection", "(I)V", "elements", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement;", "getElements", "setElements", MasterWatermarkJsonReader.BitmapChild.GRADIENT_ORIENTATION, "getGradientOrientation$annotations", "getGradientOrientation", "()Ljava/lang/Integer;", "setGradientOrientation", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "height", "getHeight", "()F", "setHeight", "(F)V", MasterWatermarkJsonReader.BitmapChild.HEIGHT_INCLUDE_MARGIN, "", "getHeightIncludeMargin", "()Z", "setHeightIncludeMargin", "(Z)V", "layout", "getLayout$annotations", "getLayout", "setLayout", MasterWatermarkJsonReader.ElementChild.WEIGHT, "getLayoutWeight", "setLayoutWeight", MasterWatermarkJsonReader.BitmapChild.DRAW_FIRST, "getNeedDrawFirst", "setNeedDrawFirst", "orientation", "getOrientation$annotations", "getOrientation", "setOrientation", "position", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap$Position;", "getPosition", "()Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap$Position;", "setPosition", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap$Position;)V", "rotation", "getRotation$annotations", "getRotation", "setRotation", "width", "getWidth", "setWidth", MasterWatermarkJsonReader.BitmapChild.WIDTH_INCLUDE_MARGIN, "getWidthIncludeMargin", "()Ljava/lang/Boolean;", "setWidthIncludeMargin", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "findContainerElements", "", "", "results", "childElements", "findElementById", "id", "findElementByIdInElements", "findGroupElementInElements", "tempElements", "findGroupElements", "findSpecElementInElements", "type", "findSpecificTypeElements", "findVaryGravityElements", "isColorsMatched", "toString", "Companion", "Composite", "Position", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatermarkBitmap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkBitmap.kt\ncom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,297:1\n1855#2,2:298\n1855#2,2:300\n766#2:302\n857#2,2:303\n1855#2,2:305\n1855#2,2:307\n*S KotlinDebug\n*F\n+ 1 WatermarkBitmap.kt\ncom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap\n*L\n170#1:298,2\n200#1:300,2\n216#1:302\n216#1:303,2\n224#1:305,2\n258#1:307,2\n*E\n"})
/* loaded from: classes9.dex */
public final class WatermarkBitmap {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "WatermarkBitmap";
    private List<Float> colorPositions;
    private Composite composite;
    private List<Float> coordinateArray;
    private int direction;
    private List<WatermarkElement> elements;
    private boolean heightIncludeMargin;
    private Integer layout;
    private Integer layoutWeight;
    private boolean needDrawFirst;
    private int orientation;
    private Position position;
    private Integer rotation;
    private Boolean widthIncludeMargin = Boolean.FALSE;
    private float width = -1.0f;
    private float height = -1.0f;
    private List<String> colors = new ArrayList();
    private List<String> colorsNormal = new ArrayList();
    private List<String> colorsP3 = new ArrayList();
    private Integer gradientOrientation = 1;

    /* compiled from: WatermarkBitmap.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap$Companion;", "", "()V", "TAG", "", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: WatermarkBitmap.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\rH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap$Position;", "", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap;)V", MasterWatermarkJsonReader.PositionChild.BORDER_X, "", "getBorderX", "()F", "setBorderX", "(F)V", MasterWatermarkJsonReader.PositionChild.BORDER_Y, "getBorderY", "setBorderY", "gravity", "", "getGravity", "()Ljava/lang/String;", "setGravity", "(Ljava/lang/String;)V", "toString", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public final class Position {
        private float borderX;
        private float borderY;
        private String gravity;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public Position() {
        }

        public final float getBorderX() {
            return this.borderX;
        }

        public final float getBorderY() {
            return this.borderY;
        }

        public final String getGravity() {
            return this.gravity;
        }

        public final void setBorderX(float f) {
            this.borderX = f;
        }

        public final void setBorderY(float f) {
            this.borderY = f;
        }

        public final void setGravity(String str) {
            this.gravity = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Position(borderX=");
            sb.append(this.borderX);
            sb.append(", borderY=");
            sb.append(this.borderY);
            sb.append(", gravity=");
            return q15.a(sb, this.gravity, ')');
        }
    }

    private final WatermarkElement findElementByIdInElements(List<WatermarkElement> list, int i) {
        List<WatermarkElement> elements;
        WatermarkElement findElementByIdInElements;
        for (WatermarkElement watermarkElement : list) {
            if (watermarkElement.getId() == i) {
                return watermarkElement;
            }
            if (!(!watermarkElement.isElements() || (elements = watermarkElement.getElements()) == null || (findElementByIdInElements = findElementByIdInElements(elements, i)) == null)) {
                return findElementByIdInElements;
            }
        }
        return null;
    }

    private final void findGroupElementInElements(List<WatermarkElement> list, List<WatermarkElement> list2) {
        List<WatermarkElement> elements;
        for (WatermarkElement watermarkElement : list2) {
            if (Intrinsics.areEqual(watermarkElement.getAsGroup(), Boolean.TRUE)) {
                list.add(watermarkElement);
            } else if (watermarkElement.isElements() && (elements = watermarkElement.getElements()) != null) {
                Intrinsics.checkNotNull(elements, "null cannot be cast to non-null type kotlin.collections.MutableList<com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement>");
                findGroupElementInElements(list, TypeIntrinsics.asMutableList(elements));
            }
        }
    }

    private final void findSpecElementInElements(List<WatermarkElement> list, List<WatermarkElement> list2, String str) {
        String str2;
        for (WatermarkElement watermarkElement : list2) {
            if (watermarkElement.isElements()) {
                if (str == null) {
                    list.add(watermarkElement);
                }
                List<WatermarkElement> elements = watermarkElement.getElements();
                if (elements != null) {
                    Intrinsics.checkNotNull(elements, "null cannot be cast to non-null type kotlin.collections.MutableList<com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement>");
                    findSpecElementInElements(list, TypeIntrinsics.asMutableList(elements), str);
                }
            } else {
                WatermarkElement.ElementContent content = watermarkElement.getContent();
                if (content != null) {
                    str2 = content.getType();
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str2, str) || str == null) {
                    list.add(watermarkElement);
                }
            }
        }
    }

    public final List<WatermarkElement> findContainerElements() {
        ArrayList arrayList = new ArrayList();
        List<WatermarkElement> list = this.elements;
        if (list != null) {
            findContainerElements(arrayList, TypeIntrinsics.asMutableList(list));
        }
        return arrayList;
    }

    public final WatermarkElement findElementById(int i) {
        List<WatermarkElement> list = this.elements;
        if (list != null) {
            return findElementByIdInElements(list, i);
        }
        return null;
    }

    public final List<WatermarkElement> findGroupElements() {
        ArrayList arrayList = new ArrayList();
        List<WatermarkElement> list = this.elements;
        if (list != null) {
            findGroupElementInElements(arrayList, TypeIntrinsics.asMutableList(list));
        }
        return arrayList;
    }

    public final List<WatermarkElement> findSpecificTypeElements(String str) {
        ArrayList arrayList = new ArrayList();
        List<WatermarkElement> list = this.elements;
        if (list != null) {
            findSpecElementInElements(arrayList, TypeIntrinsics.asMutableList(list), str);
        }
        return arrayList;
    }

    public final List<WatermarkElement> findVaryGravityElements() {
        ArrayList arrayList = new ArrayList();
        List<WatermarkElement> list = this.elements;
        if (list != null) {
            findSpecElementInElements(arrayList, TypeIntrinsics.asMutableList(list), null);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (Intrinsics.areEqual(((WatermarkElement) obj).getVaryGravity(), Boolean.TRUE)) {
                arrayList2.add(obj);
            }
        }
        return TypeIntrinsics.asMutableList(arrayList2);
    }

    public final List<Float> getColorPositions() {
        return this.colorPositions;
    }

    public final List<String> getColors() {
        return this.colors;
    }

    public final List<String> getColorsNormal() {
        return this.colorsNormal;
    }

    public final List<String> getColorsP3() {
        return this.colorsP3;
    }

    public final Composite getComposite() {
        return this.composite;
    }

    public final List<Float> getCoordinateArray() {
        return this.coordinateArray;
    }

    public final int getDirection() {
        return this.direction;
    }

    public final List<WatermarkElement> getElements() {
        return this.elements;
    }

    public final Integer getGradientOrientation() {
        return this.gradientOrientation;
    }

    public final float getHeight() {
        return this.height;
    }

    public final boolean getHeightIncludeMargin() {
        return this.heightIncludeMargin;
    }

    public final Integer getLayout() {
        return this.layout;
    }

    public final Integer getLayoutWeight() {
        return this.layoutWeight;
    }

    public final boolean getNeedDrawFirst() {
        return this.needDrawFirst;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final Position getPosition() {
        return this.position;
    }

    public final Integer getRotation() {
        return this.rotation;
    }

    public final float getWidth() {
        return this.width;
    }

    public final Boolean getWidthIncludeMargin() {
        return this.widthIncludeMargin;
    }

    public final boolean isColorsMatched() {
        if (Intrinsics.areEqual(this.colorsNormal, this.colors) || Intrinsics.areEqual(this.colorsP3, this.colors)) {
            return true;
        }
        return false;
    }

    public final void setColorPositions(List<Float> list) {
        this.colorPositions = list;
    }

    public final void setColors(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.colors = list;
    }

    public final void setColorsNormal(List<String> list) {
        this.colorsNormal = list;
    }

    public final void setColorsP3(List<String> list) {
        this.colorsP3 = list;
    }

    public final void setComposite(Composite composite) {
        this.composite = composite;
    }

    public final void setCoordinateArray(List<Float> list) {
        this.coordinateArray = list;
    }

    public final void setDirection(int i) {
        this.direction = i;
    }

    public final void setElements(List<WatermarkElement> list) {
        this.elements = list;
    }

    public final void setGradientOrientation(Integer num) {
        this.gradientOrientation = num;
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public final void setHeightIncludeMargin(boolean z) {
        this.heightIncludeMargin = z;
    }

    public final void setLayout(Integer num) {
        this.layout = num;
    }

    public final void setLayoutWeight(Integer num) {
        this.layoutWeight = num;
    }

    public final void setNeedDrawFirst(boolean z) {
        this.needDrawFirst = z;
    }

    public final void setOrientation(int i) {
        this.orientation = i;
    }

    public final void setPosition(Position position) {
        this.position = position;
    }

    public final void setRotation(Integer num) {
        this.rotation = num;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public final void setWidthIncludeMargin(Boolean bool) {
        this.widthIncludeMargin = bool;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WatermarkBitmap(direction=");
        sb.append(this.direction);
        sb.append(", rotation=");
        sb.append(this.rotation);
        sb.append(", orientation=");
        sb.append(this.orientation);
        sb.append(", layout = ");
        sb.append(this.layout);
        sb.append(" position=");
        sb.append(this.position);
        sb.append(", widthIncludeMargin = ");
        sb.append(this.widthIncludeMargin);
        sb.append(", heightIncludeMargin = ");
        sb.append(this.heightIncludeMargin);
        sb.append(", composite=");
        sb.append(this.composite);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", elements=");
        sb.append(this.elements);
        sb.append(", colors=");
        sb.append(this.colors);
        sb.append(", colorsNormal=");
        sb.append(this.colorsNormal);
        sb.append(", colorsP3=");
        sb.append(this.colorsP3);
        sb.append(", colorPositions=");
        sb.append(this.colorPositions);
        sb.append(", coordinateArray=");
        sb.append(this.coordinateArray);
        sb.append(", gradientOrientation=");
        sb.append(this.gradientOrientation);
        sb.append(", needDrawFirst=");
        return lg2.c(sb, this.needDrawFirst, ')');
    }

    private final void findContainerElements(List<WatermarkElement> list, List<WatermarkElement> list2) {
        for (WatermarkElement watermarkElement : list2) {
            if (watermarkElement.isElements()) {
                list.add(watermarkElement);
                List<WatermarkElement> elements = watermarkElement.getElements();
                if (elements != null) {
                    Intrinsics.checkNotNull(elements, "null cannot be cast to non-null type kotlin.collections.MutableList<com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement>");
                    findContainerElements(list, TypeIntrinsics.asMutableList(elements));
                }
            }
        }
    }

    /* compiled from: WatermarkBitmap.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016R \u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u00020\u0004X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap$Composite;", "", "()V", "position", "", "getPosition$annotations", "getPosition", "()I", "setPosition", "(I)V", "textSize", "getTextSize$annotations", "getTextSize", "setTextSize", "toString", "", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Composite {
        private int textSize = 1;
        private int position = 3;

        public final int getPosition() {
            return this.position;
        }

        public final int getTextSize() {
            return this.textSize;
        }

        public final void setPosition(int i) {
            this.position = i;
        }

        public final void setTextSize(int i) {
            this.textSize = i;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Composite(textSize=");
            sb.append(this.textSize);
            sb.append(", position=");
            return kj1.a(sb, this.position, ')');
        }

        public static /* synthetic */ void getPosition$annotations() {
        }

        public static /* synthetic */ void getTextSize$annotations() {
        }
    }

    public static /* synthetic */ void getDirection$annotations() {
    }

    public static /* synthetic */ void getGradientOrientation$annotations() {
    }

    public static /* synthetic */ void getLayout$annotations() {
    }

    public static /* synthetic */ void getOrientation$annotations() {
    }

    public static /* synthetic */ void getRotation$annotations() {
    }
}
