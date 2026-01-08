package com.oplus.gallery.framework.abilities.watermark.masterstyle;

import com.google.gson.JsonObject;
import com.oplus.aiunit.vision.wr3;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkElement.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0004cdefB\u0005¢\u0006\u0002\u0010\u0002J\n\u0010Z\u001a\u00060\u0012R\u00020\u0000J\u0006\u0010[\u001a\u00020\u000bJ\u0006\u0010\\\u001a\u00020\u000bJ\u0006\u0010]\u001a\u00020\u000bJ\u0006\u0010^\u001a\u00020\u000bJ\u0006\u0010_\u001a\u00020\u000bJ\u0006\u0010`\u001a\u00020\u000bJ\u0006\u0010a\u001a\u00020\u000bJ\b\u0010b\u001a\u00020JH\u0016R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\b\u0018\u00010\u0012R\u00020\u0000X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R$\u0010*\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0016\n\u0002\u0010\t\u0012\u0004\b+\u0010\u0002\u001a\u0004\b,\u0010\u0006\"\u0004\b-\u0010\bR\u001e\u0010.\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b.\u0010\r\"\u0004\b/\u0010\u000fR\u000e\u00100\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u001e\u00101\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b2\u0010\u0006\"\u0004\b3\u0010\bR \u00104\u001a\b\u0018\u000105R\u00020\u0000X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R \u0010:\u001a\b\u0018\u00010;R\u00020\u0000X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u001f\"\u0004\bB\u0010!R\"\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u001f\"\u0004\bE\u0010!R\u001e\u0010F\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\bG\u0010\u0006\"\u0004\bH\u0010\bR \u0010I\u001a\u00020JX\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bK\u0010\u0002\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001e\u0010P\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\bQ\u0010\r\"\u0004\bR\u0010\u000fR\u001a\u0010S\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0019\"\u0004\bU\u0010\u001bR\u0012\u0010V\u001a\u0004\u0018\u00010WX\u000e¢\u0006\u0004\n\u0002\u0010XR\u0012\u0010Y\u001a\u0004\u0018\u00010WX\u000e¢\u0006\u0004\n\u0002\u0010X¨\u0006g"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement;", "", "()V", "affinityId", "", "getAffinityId", "()Ljava/lang/Integer;", "setAffinityId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "asGroup", "", "getAsGroup", "()Ljava/lang/Boolean;", "setAsGroup", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "content", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ElementContent;", "getContent", "()Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ElementContent;", "setContent", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ElementContent;)V", "editable", "getEditable", "()Z", "setEditable", "(Z)V", "elements", "", "getElements", "()Ljava/util/List;", "setElements", "(Ljava/util/List;)V", "groupId", "getGroupId", "()I", "setGroupId", "(I)V", "id", "getId", "setId", MasterWatermarkJsonReader.ElementChild.INNER_LAYOUT, "getInnerLayout$annotations", "getInnerLayout", "setInnerLayout", MasterWatermarkJsonReader.ElementChild.IS_HIGH_PIXEL_4K_LIVE_IMAGE, "setHighPixel4kLiveImage", MasterWatermarkJsonReader.ElementChild.IS_XPAN_IMAGE, MasterWatermarkJsonReader.ElementChild.WEIGHT, "getLayoutWeight", "setLayoutWeight", MasterWatermarkJsonReader.ElementChild.PAINT, "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ElementPaint;", "getPaint", "()Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ElementPaint;", "setPaint", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ElementPaint;)V", "position", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ElementPosition;", "getPosition", "()Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ElementPosition;", "setPosition", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ElementPosition;)V", "possibleNextIds", "getPossibleNextIds", "setPossibleNextIds", "possiblePreviousIds", "getPossiblePreviousIds", "setPossiblePreviousIds", "replaceId", "getReplaceId", "setReplaceId", "spaceUse", "", "getSpaceUse$annotations", "getSpaceUse", "()Ljava/lang/String;", "setSpaceUse", "(Ljava/lang/String;)V", "varyGravity", "getVaryGravity", "setVaryGravity", "visible", "getVisible", "setVisible", "xpanMaxScale", "", "Ljava/lang/Double;", "xpanMinScale", "createSpaceElement", "isAsGroupElements", "isCircleShape", "isElements", "isImage", "isRectangleShape", "isShape", "isText", "toString", "ContentColorCard", "ElementContent", "ElementPaint", "ElementPosition", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class WatermarkElement {
    private Integer affinityId;
    private Boolean asGroup;
    private ElementContent content;
    private boolean editable;
    private List<WatermarkElement> elements;
    private int groupId;
    private int id;
    private Integer innerLayout;
    private boolean isXpanImage;
    private Integer layoutWeight;
    private ElementPaint paint;
    private ElementPosition position;
    private List<Integer> possibleNextIds;
    private List<Integer> possiblePreviousIds;
    private Integer replaceId;
    private Boolean varyGravity;
    private Double xpanMaxScale;
    private Double xpanMinScale;
    private boolean visible = true;
    private String spaceUse = WatermarkElementKt.SPACE_USE_OCCUPY;
    private Boolean isHighPixel4kLiveImage = Boolean.FALSE;

    public final ElementContent createSpaceElement() {
        ElementContent elementContent = new ElementContent();
        elementContent.setType("space");
        return elementContent;
    }

    public final Integer getAffinityId() {
        return this.affinityId;
    }

    public final Boolean getAsGroup() {
        return this.asGroup;
    }

    public final ElementContent getContent() {
        return this.content;
    }

    public final boolean getEditable() {
        return this.editable;
    }

    public final List<WatermarkElement> getElements() {
        return this.elements;
    }

    public final int getGroupId() {
        return this.groupId;
    }

    public final int getId() {
        return this.id;
    }

    public final Integer getInnerLayout() {
        return this.innerLayout;
    }

    public final Integer getLayoutWeight() {
        return this.layoutWeight;
    }

    public final ElementPaint getPaint() {
        return this.paint;
    }

    public final ElementPosition getPosition() {
        return this.position;
    }

    public final List<Integer> getPossibleNextIds() {
        return this.possibleNextIds;
    }

    public final List<Integer> getPossiblePreviousIds() {
        return this.possiblePreviousIds;
    }

    public final Integer getReplaceId() {
        return this.replaceId;
    }

    public final String getSpaceUse() {
        return this.spaceUse;
    }

    public final Boolean getVaryGravity() {
        return this.varyGravity;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final boolean isAsGroupElements() {
        if (!isElements() || !Intrinsics.areEqual(this.asGroup, Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public final boolean isCircleShape() {
        String str;
        ElementContent elementContent = this.content;
        String str2 = null;
        if (elementContent != null) {
            str = elementContent.getType();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "shape")) {
            ElementContent elementContent2 = this.content;
            if (elementContent2 != null) {
                str2 = elementContent2.getShape();
            }
            if (Intrinsics.areEqual(str2, "circle")) {
                return true;
            }
        }
        return false;
    }

    public final boolean isElements() {
        String str;
        ElementContent elementContent = this.content;
        if (elementContent != null) {
            str = elementContent.getType();
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "elements");
    }

    public final Boolean isHighPixel4kLiveImage() {
        return this.isHighPixel4kLiveImage;
    }

    public final boolean isImage() {
        String str;
        ElementContent elementContent = this.content;
        if (elementContent != null) {
            str = elementContent.getType();
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "image");
    }

    public final boolean isRectangleShape() {
        String str;
        ElementContent elementContent = this.content;
        String str2 = null;
        if (elementContent != null) {
            str = elementContent.getType();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "shape")) {
            ElementContent elementContent2 = this.content;
            if (elementContent2 != null) {
                str2 = elementContent2.getShape();
            }
            if (Intrinsics.areEqual(str2, "rectangle")) {
                return true;
            }
        }
        return false;
    }

    public final boolean isShape() {
        String str;
        ElementContent elementContent = this.content;
        if (elementContent != null) {
            str = elementContent.getType();
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "shape");
    }

    public final boolean isText() {
        String str;
        ElementContent elementContent = this.content;
        if (elementContent != null) {
            str = elementContent.getType();
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "text");
    }

    public final void setAffinityId(Integer num) {
        this.affinityId = num;
    }

    public final void setAsGroup(Boolean bool) {
        this.asGroup = bool;
    }

    public final void setContent(ElementContent elementContent) {
        this.content = elementContent;
    }

    public final void setEditable(boolean z) {
        this.editable = z;
    }

    public final void setElements(List<WatermarkElement> list) {
        this.elements = list;
    }

    public final void setGroupId(int i) {
        this.groupId = i;
    }

    public final void setHighPixel4kLiveImage(Boolean bool) {
        this.isHighPixel4kLiveImage = bool;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setInnerLayout(Integer num) {
        this.innerLayout = num;
    }

    public final void setLayoutWeight(Integer num) {
        this.layoutWeight = num;
    }

    public final void setPaint(ElementPaint elementPaint) {
        this.paint = elementPaint;
    }

    public final void setPosition(ElementPosition elementPosition) {
        this.position = elementPosition;
    }

    public final void setPossibleNextIds(List<Integer> list) {
        this.possibleNextIds = list;
    }

    public final void setPossiblePreviousIds(List<Integer> list) {
        this.possiblePreviousIds = list;
    }

    public final void setReplaceId(Integer num) {
        this.replaceId = num;
    }

    public final void setSpaceUse(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.spaceUse = str;
    }

    public final void setVaryGravity(Boolean bool) {
        this.varyGravity = bool;
    }

    public final void setVisible(boolean z) {
        this.visible = z;
    }

    public String toString() {
        return "WatermarkElement(id=" + this.id + ", groupId=" + this.groupId + ", visible=" + this.visible + ", editable=" + this.editable + ", varyGravity=" + this.varyGravity + ", affinityId=" + this.affinityId + ", possibleNextIds=" + this.possibleNextIds + ", possiblePreviousIds=" + this.possiblePreviousIds + ", replaceId=" + this.replaceId + ", content=" + this.content + ", position=" + this.position + ", paint=" + this.paint + ", layoutWeight=" + this.layoutWeight + ", elements=" + this.elements + ", asGroup=" + this.asGroup + ", spaceUse=" + this.spaceUse + ", innerLayout=" + this.innerLayout + ", isXpanImage = " + this.isXpanImage + ", xpanMaxScale = " + this.xpanMaxScale + ", xpanMinScale = " + this.xpanMinScale + ')';
    }

    /* compiled from: WatermarkElement.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0016R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001e\u0010\r\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR \u0010\u0013\u001a\u00020\u0004X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0014\u0010\u0002\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\b¨\u0006!"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ContentColorCard;", "", "()V", MasterWatermarkJsonReader.ColorCard.COLOR_BLUR_SCOPE, "", "getColorBlurScope", "()Ljava/lang/Integer;", "setColorBlurScope", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", MasterWatermarkJsonReader.ColorCard.COLOR_COUNT, "getColorCount", "setColorCount", MasterWatermarkJsonReader.ColorCard.COLOR_DISTANCE, "getColorDistance", "setColorDistance", MasterWatermarkJsonReader.ColorCard.COLOR_RADIUS, "getColorRadius", "setColorRadius", MasterWatermarkJsonReader.ColorCard.COLOR_TYPE, "getColorType$annotations", "getColorType", "()I", "setColorType", "(I)V", MasterWatermarkJsonReader.ColorCard.COLOR_X, "getColorX", "setColorX", MasterWatermarkJsonReader.ColorCard.COLOR_Y, "getColorY", "setColorY", "toString", "", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class ContentColorCard {
        private Integer colorBlurScope;
        private Integer colorCount;
        private Integer colorDistance;
        private Integer colorRadius;
        private int colorType;
        private Integer colorX;
        private Integer colorY;

        public final Integer getColorBlurScope() {
            return this.colorBlurScope;
        }

        public final Integer getColorCount() {
            return this.colorCount;
        }

        public final Integer getColorDistance() {
            return this.colorDistance;
        }

        public final Integer getColorRadius() {
            return this.colorRadius;
        }

        public final int getColorType() {
            return this.colorType;
        }

        public final Integer getColorX() {
            return this.colorX;
        }

        public final Integer getColorY() {
            return this.colorY;
        }

        public final void setColorBlurScope(Integer num) {
            this.colorBlurScope = num;
        }

        public final void setColorCount(Integer num) {
            this.colorCount = num;
        }

        public final void setColorDistance(Integer num) {
            this.colorDistance = num;
        }

        public final void setColorRadius(Integer num) {
            this.colorRadius = num;
        }

        public final void setColorType(int i) {
            this.colorType = i;
        }

        public final void setColorX(Integer num) {
            this.colorX = num;
        }

        public final void setColorY(Integer num) {
            this.colorY = num;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ContentColorCard(colorX='");
            sb.append(this.colorX);
            sb.append("', colorY=");
            sb.append(this.colorY);
            sb.append(", colorDistance=");
            sb.append(this.colorDistance);
            sb.append(", orientation=");
            sb.append(this.colorType);
            sb.append(", colorCount=");
            sb.append(this.colorCount);
            sb.append(", colorRadius=");
            sb.append(this.colorRadius);
            sb.append(", colorBlurScope=");
            return wr3.b(sb, this.colorBlurScope, ')');
        }

        public static /* synthetic */ void getColorType$annotations() {
        }
    }

    /* compiled from: WatermarkElement.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b-\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010]\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0016\n\u0002\u0010\u001c\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010\bR\u001e\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010-\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\u001e\u00100\u001a\u0004\u0018\u000101X\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b0\u00102\"\u0004\b3\u00104R\u0012\u00106\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0004\n\u0002\u0010,R\u0012\u00107\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0004\n\u0002\u0010,R\u001c\u00108\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0006\"\u0004\b:\u0010\bR\u001c\u0010;\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0006\"\u0004\b=\u0010\bR$\u0010>\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0016\n\u0002\u0010\u001c\u0012\u0004\b?\u0010\u0017\u001a\u0004\b@\u0010\u0019\"\u0004\bA\u0010\u001bR\u0018\u0010B\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\n\n\u0002\u0010\u001c\u0012\u0004\bC\u0010\u0017R\"\u0010D\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bE\u0010\u0017\u001a\u0004\bF\u0010\u0006\"\u0004\bG\u0010\bR$\u0010H\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0016\n\u0002\u0010\u001c\u0012\u0004\bI\u0010\u0017\u001a\u0004\bJ\u0010\u0019\"\u0004\bK\u0010\u001bR\"\u0010L\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bM\u0010\u0017\u001a\u0004\bN\u0010\u0006\"\u0004\bO\u0010\bR \u0010P\u001a\u00020\u0004X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bQ\u0010\u0017\u001a\u0004\bR\u0010\u0006\"\u0004\bS\u0010\bR\u001e\u0010T\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\bU\u0010)\"\u0004\bV\u0010+R\u001e\u0010W\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\bX\u0010)\"\u0004\bY\u0010+R\u001e\u0010Z\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\b[\u0010)\"\u0004\b\\\u0010+¨\u0006^"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ElementContent;", "", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement;)V", MasterWatermarkJsonReader.ElementContentChild.AI_CONTENT, "", "getAiContent", "()Ljava/lang/String;", "setAiContent", "(Ljava/lang/String;)V", "aiContentIndex", "", "getAiContentIndex", "()I", "setAiContentIndex", "(I)V", "bitmap", "getBitmap", "setBitmap", MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME, "getBitmapResName", "setBitmapResName", MasterWatermarkJsonReader.ElementContentChild.BITMAP_SOURCE_TYPE, "getBitmapSourceType$annotations", "()V", "getBitmapSourceType", "()Ljava/lang/Integer;", "setBitmapSourceType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", MasterWatermarkJsonReader.ElementContentChild.COLOR_CARD, "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ContentColorCard;", "getColorCard", "()Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ContentColorCard;", "setColorCard", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ContentColorCard;)V", "content", "getContent", "setContent", MasterWatermarkJsonReader.ElementContentChild.DIAMETER, "", "getDiameter", "()Ljava/lang/Float;", "setDiameter", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "height", "getHeight", "setHeight", MasterWatermarkJsonReader.ElementContentChild.IS_EXTEND_MODEL, "", "()Ljava/lang/Boolean;", "setExtendModel", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", MasterWatermarkJsonReader.ElementContentChild.TEXTVIEW_MAX_WIDTH, MasterWatermarkJsonReader.ElementContentChild.TEXTVIEW_MAX_WIDTH_HORIZONTAL, "md5", "getMd5", "setMd5", MasterWatermarkJsonReader.ElementContentChild.MODEL_SUFFIX, "getModelSuffix", "setModelSuffix", "orientation", "getOrientation$annotations", "getOrientation", "setOrientation", MasterWatermarkJsonReader.ElementContentChild.SCALE_TYPE, "getScaleType$annotations", "shape", "getShape$annotations", "getShape", "setShape", MasterWatermarkJsonReader.ElementContentChild.TEXT_SOURCE, "getTextSource$annotations", "getTextSource", "setTextSource", MasterWatermarkJsonReader.ElementContentChild.TEXT_SOURCE_PART, "getTextSourcePart$annotations", "getTextSourcePart", "setTextSourcePart", "type", "getType$annotations", "getType", "setType", "width", "getWidth", "setWidth", MasterWatermarkJsonReader.ElementContentChild.XPAN_HEIGHT, "getXpanHeight", "setXpanHeight", MasterWatermarkJsonReader.ElementContentChild.XPAN_WIDTH, "getXpanWidth", "setXpanWidth", "toString", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public final class ElementContent {
        private String aiContent;
        private int aiContentIndex;
        private String bitmap;
        private String bitmapResName;
        private Integer bitmapSourceType;
        private ContentColorCard colorCard;
        private String content;
        private Float diameter;
        private Float height;
        private Float maxWidth;
        private Float maxWidthHorizontal;
        private String md5;
        private String modelSuffix;
        private Integer orientation;
        private Integer scaleType;
        private String shape;
        private Integer textSource;
        private String textSourcePart;
        private Float width;
        private Float xpanHeight;
        private Float xpanWidth;
        private String type = "text";
        private Boolean isExtendModel = Boolean.FALSE;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public ElementContent() {
        }

        public final String getAiContent() {
            return this.aiContent;
        }

        public final int getAiContentIndex() {
            return this.aiContentIndex;
        }

        public final String getBitmap() {
            return this.bitmap;
        }

        public final String getBitmapResName() {
            return this.bitmapResName;
        }

        public final Integer getBitmapSourceType() {
            return this.bitmapSourceType;
        }

        public final ContentColorCard getColorCard() {
            return this.colorCard;
        }

        public final String getContent() {
            return this.content;
        }

        public final Float getDiameter() {
            return this.diameter;
        }

        public final Float getHeight() {
            return this.height;
        }

        public final String getMd5() {
            return this.md5;
        }

        public final String getModelSuffix() {
            return this.modelSuffix;
        }

        public final Integer getOrientation() {
            return this.orientation;
        }

        public final String getShape() {
            return this.shape;
        }

        public final Integer getTextSource() {
            return this.textSource;
        }

        public final String getTextSourcePart() {
            return this.textSourcePart;
        }

        public final String getType() {
            return this.type;
        }

        public final Float getWidth() {
            return this.width;
        }

        public final Float getXpanHeight() {
            return this.xpanHeight;
        }

        public final Float getXpanWidth() {
            return this.xpanWidth;
        }

        public final Boolean isExtendModel() {
            return this.isExtendModel;
        }

        public final void setAiContent(String str) {
            this.aiContent = str;
        }

        public final void setAiContentIndex(int i) {
            this.aiContentIndex = i;
        }

        public final void setBitmap(String str) {
            this.bitmap = str;
        }

        public final void setBitmapResName(String str) {
            this.bitmapResName = str;
        }

        public final void setBitmapSourceType(Integer num) {
            this.bitmapSourceType = num;
        }

        public final void setColorCard(ContentColorCard contentColorCard) {
            this.colorCard = contentColorCard;
        }

        public final void setContent(String str) {
            this.content = str;
        }

        public final void setDiameter(Float f) {
            this.diameter = f;
        }

        public final void setExtendModel(Boolean bool) {
            this.isExtendModel = bool;
        }

        public final void setHeight(Float f) {
            this.height = f;
        }

        public final void setMd5(String str) {
            this.md5 = str;
        }

        public final void setModelSuffix(String str) {
            this.modelSuffix = str;
        }

        public final void setOrientation(Integer num) {
            this.orientation = num;
        }

        public final void setShape(String str) {
            this.shape = str;
        }

        public final void setTextSource(Integer num) {
            this.textSource = num;
        }

        public final void setTextSourcePart(String str) {
            this.textSourcePart = str;
        }

        public final void setType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.type = str;
        }

        public final void setWidth(Float f) {
            this.width = f;
        }

        public final void setXpanHeight(Float f) {
            this.xpanHeight = f;
        }

        public final void setXpanWidth(Float f) {
            this.xpanWidth = f;
        }

        public String toString() {
            return "ElementContent(type='" + this.type + "', textSource=" + this.textSource + ", textSourcePart=" + this.textSourcePart + ", orientation=" + this.orientation + ", shape=" + this.shape + ", diameter=" + this.diameter + ", width=" + this.width + ", height=" + this.height + ", scaleType=" + this.scaleType + ", content=" + this.content + ", aiContent=" + this.aiContent + ", aiContentIndex=" + this.aiContentIndex + ", maxWidth=" + this.maxWidth + ", bitmapSourceType=" + this.bitmapSourceType + ", md5=" + this.md5 + ", bitmap=" + this.bitmap + ", bitmapResName=" + this.bitmapResName + ", colorCard=" + this.colorCard + ", xpanWidth=" + this.xpanWidth + ", xpanHeight=" + this.xpanHeight + ", maxWidthHorizontal=" + this.maxWidthHorizontal + ')';
        }

        public static /* synthetic */ void getBitmapSourceType$annotations() {
        }

        public static /* synthetic */ void getOrientation$annotations() {
        }

        private static /* synthetic */ void getScaleType$annotations() {
        }

        public static /* synthetic */ void getShape$annotations() {
        }

        public static /* synthetic */ void getTextSource$annotations() {
        }

        public static /* synthetic */ void getTextSourcePart$annotations() {
        }

        public static /* synthetic */ void getType$annotations() {
        }
    }

    /* compiled from: WatermarkElement.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\bB\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\t\u0010\u0001\u001a\u00020\u0010H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000eR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 R\u001c\u0010*\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R \u0010-\u001a\u00020.X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010$\"\u0004\b7\u0010&R \u00108\u001a\u00020.X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b9\u00100\u001a\u0004\b:\u00102\"\u0004\b;\u00104R\u001a\u0010<\u001a\u00020.X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00102\"\u0004\b>\u00104R\u001a\u0010?\u001a\u00020.X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u00102\"\u0004\bA\u00104R \u0010B\u001a\u00020.X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bC\u00100\u001a\u0004\bD\u00102\"\u0004\bE\u00104R\u001e\u0010F\u001a\u0004\u0018\u00010.X\u000e¢\u0006\u0010\n\u0002\u0010K\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001e\u0010L\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\bM\u0010\u001e\"\u0004\bN\u0010 R\u001a\u0010O\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0006\"\u0004\bQ\u0010\bR\u001a\u0010R\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0006\"\u0004\bT\u0010\bR\u001e\u0010U\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\bV\u0010\u001e\"\u0004\bW\u0010 R\u001c\u0010X\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010$\"\u0004\bZ\u0010&R\u001a\u0010[\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0006\"\u0004\b]\u0010\bR\u001a\u0010^\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0006\"\u0004\b`\u0010\bR\u001e\u0010a\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\bb\u0010\u001e\"\u0004\bc\u0010 R\u001e\u0010d\u001a\u0004\u0018\u00010.X\u000e¢\u0006\u0010\n\u0002\u0010K\u001a\u0004\be\u0010H\"\u0004\bf\u0010JR\u001c\u0010g\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010$\"\u0004\bi\u0010&R\u001e\u0010j\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\bk\u0010\u001e\"\u0004\bl\u0010 R\u001c\u0010m\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010$\"\u0004\bo\u0010&R\"\u0010p\u001a\n\u0012\u0004\u0012\u00020q\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\f\"\u0004\bs\u0010\u000eR\u001a\u0010t\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010\u0006\"\u0004\bv\u0010\bR\u001a\u0010w\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010\u0006\"\u0004\by\u0010\bR\u001c\u0010z\u001a\u0004\u0018\u00010{X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010}\"\u0004\b~\u0010R\u001d\u0010\u0001\u001a\u00020.X\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0001\u00102\"\u0005\b\u0001\u00104R!\u0010\u0001\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0012\n\u0002\u0010!\u001a\u0005\b\u0001\u0010\u001e\"\u0005\b\u0001\u0010 R \u0010\u0001\u001a\u00030\u0001X\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u0014\u0010\u0001\u001a\u0004\u0018\u00010qX\u000e¢\u0006\u0005\n\u0003\u0010\u0001R\u0014\u0010\u0001\u001a\u0004\u0018\u00010qX\u000e¢\u0006\u0005\n\u0003\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ElementPaint;", "", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement;)V", "alpha", "", "getAlpha", "()F", "setAlpha", "(F)V", MasterWatermarkJsonReader.ElementPaintChild.COLOR_POSITION, "", "getColorPositions", "()Ljava/util/List;", "setColorPositions", "(Ljava/util/List;)V", "colors", "", "getColors", "setColors", WatermarkMasterStyleKt.COLORS_NORMAL_GAMUT, "getColorsNormal", "setColorsNormal", WatermarkMasterStyleKt.COLORS_P3_GAMUT, "getColorsP3", "setColorsP3", MasterWatermarkJsonReader.ElementPaintChild.COORDINATE_ARRAY, "getCoordinateArray", "setCoordinateArray", "darkAlpha", "getDarkAlpha", "()Ljava/lang/Float;", "setDarkAlpha", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "darkColor", "getDarkColor", "()Ljava/lang/String;", "setDarkColor", "(Ljava/lang/String;)V", "defaultTextSize", "getDefaultTextSize", "setDefaultTextSize", MasterWatermarkJsonReader.ElementPaintChild.FONT, "getFont", "setFont", MasterWatermarkJsonReader.ElementPaintChild.FONT_FILE_TYPE, "", "getFontFileType$annotations", "()V", "getFontFileType", "()I", "setFontFileType", "(I)V", "fontName", "getFontName", "setFontName", MasterWatermarkJsonReader.ElementPaintChild.FONT_TYPE, "getFontType$annotations", "getFontType", "setFontType", "fontWeight", "getFontWeight", "setFontWeight", MasterWatermarkJsonReader.ElementPaintChild.FONT_WEIGHT_XPAN, "getFontWeightXpan", "setFontWeightXpan", MasterWatermarkJsonReader.ElementPaintChild.GRADIENT_TYPE, "getGradientType$annotations", "getGradientType", "setGradientType", "largeModelLength", "getLargeModelLength", "()Ljava/lang/Integer;", "setLargeModelLength", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "largeModelTextSize", "getLargeModelTextSize", "setLargeModelTextSize", MasterWatermarkJsonReader.ElementPaintChild.LETTER_SPACING, "getLetterSpacing", "setLetterSpacing", MasterWatermarkJsonReader.ElementPaintChild.LETTER_SPACING_XPAN, "getLetterSpacingXpan", "setLetterSpacingXpan", "lightAlpha", "getLightAlpha", "setLightAlpha", "lightColor", "getLightColor", "setLightColor", MasterWatermarkJsonReader.ElementPaintChild.LINE_HEIGHT, "getLineHeight", "setLineHeight", MasterWatermarkJsonReader.ElementPaintChild.LINE_HEIGHT_XPAN, "getLineHeightXpan", "setLineHeightXpan", "longContentTextSize", "getLongContentTextSize", "setLongContentTextSize", "longTextLengthThreshold", "getLongTextLengthThreshold", "setLongTextLengthThreshold", "md5", "getMd5", "setMd5", "noLogoTextSize", "getNoLogoTextSize", "setNoLogoTextSize", MasterWatermarkJsonReader.ElementPaintChild.SHADOW_COLOR, "getShadowColor", "setShadowColor", MasterWatermarkJsonReader.ElementPaintChild.SHADOW_VALUES, "", "getShadowValues", "setShadowValues", "textSize", "getTextSize", "setTextSize", MasterWatermarkJsonReader.ElementPaintChild.TEXT_SIZE_XPAN, "getTextSizeXpan", "setTextSizeXpan", "themeColors", "Lcom/google/gson/JsonObject;", "getThemeColors", "()Lcom/google/gson/JsonObject;", "setThemeColors", "(Lcom/google/gson/JsonObject;)V", MasterWatermarkJsonReader.ElementPaintChild.FONT_TTC_INDEX, "getTtcIndex", "setTtcIndex", "withLogoTextSize", "getWithLogoTextSize", "setWithLogoTextSize", MasterWatermarkJsonReader.ElementPaintChild.WITH_SHADOW, "", "getWithShadow", "()Z", "setWithShadow", "(Z)V", "xpanMaxScale", "Ljava/lang/Double;", "xpanMinScale", "toString", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public final class ElementPaint {
        private List<Float> colorPositions;
        private List<Float> coordinateArray;
        private Float darkAlpha;
        private String darkColor;
        private Float defaultTextSize;
        private String font;
        private String fontName;
        private int fontType;
        private int fontWeight;
        private int fontWeightXpan;
        private Float largeModelTextSize;
        private float letterSpacing;
        private float letterSpacingXpan;
        private Float lightAlpha;
        private String lightColor;
        private float lineHeight;
        private float lineHeightXpan;
        private Float longContentTextSize;
        private String md5;
        private Float noLogoTextSize;
        private String shadowColor;
        private List<Double> shadowValues;
        private float textSize;
        private float textSizeXpan;
        private JsonObject themeColors;
        private Float withLogoTextSize;
        private boolean withShadow;
        private Double xpanMaxScale;
        private Double xpanMinScale;
        private int fontFileType = 1;
        private int ttcIndex = -1;
        private Integer largeModelLength = 0;
        private Integer longTextLengthThreshold = 0;
        private float alpha = 1.0f;
        private int gradientType = -1;
        private List<String> colors = new ArrayList();
        private List<String> colorsNormal = new ArrayList();
        private List<String> colorsP3 = new ArrayList();

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public ElementPaint() {
            Float valueOf = Float.valueOf(0.0f);
            this.largeModelTextSize = valueOf;
            this.longContentTextSize = valueOf;
        }

        public final float getAlpha() {
            return this.alpha;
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

        public final List<Float> getCoordinateArray() {
            return this.coordinateArray;
        }

        public final Float getDarkAlpha() {
            return this.darkAlpha;
        }

        public final String getDarkColor() {
            return this.darkColor;
        }

        public final Float getDefaultTextSize() {
            return this.defaultTextSize;
        }

        public final String getFont() {
            return this.font;
        }

        public final int getFontFileType() {
            return this.fontFileType;
        }

        public final String getFontName() {
            return this.fontName;
        }

        public final int getFontType() {
            return this.fontType;
        }

        public final int getFontWeight() {
            return this.fontWeight;
        }

        public final int getFontWeightXpan() {
            return this.fontWeightXpan;
        }

        public final int getGradientType() {
            return this.gradientType;
        }

        public final Integer getLargeModelLength() {
            return this.largeModelLength;
        }

        public final Float getLargeModelTextSize() {
            return this.largeModelTextSize;
        }

        public final float getLetterSpacing() {
            return this.letterSpacing;
        }

        public final float getLetterSpacingXpan() {
            return this.letterSpacingXpan;
        }

        public final Float getLightAlpha() {
            return this.lightAlpha;
        }

        public final String getLightColor() {
            return this.lightColor;
        }

        public final float getLineHeight() {
            return this.lineHeight;
        }

        public final float getLineHeightXpan() {
            return this.lineHeightXpan;
        }

        public final Float getLongContentTextSize() {
            return this.longContentTextSize;
        }

        public final Integer getLongTextLengthThreshold() {
            return this.longTextLengthThreshold;
        }

        public final String getMd5() {
            return this.md5;
        }

        public final Float getNoLogoTextSize() {
            return this.noLogoTextSize;
        }

        public final String getShadowColor() {
            return this.shadowColor;
        }

        public final List<Double> getShadowValues() {
            return this.shadowValues;
        }

        public final float getTextSize() {
            return this.textSize;
        }

        public final float getTextSizeXpan() {
            return this.textSizeXpan;
        }

        public final JsonObject getThemeColors() {
            return this.themeColors;
        }

        public final int getTtcIndex() {
            return this.ttcIndex;
        }

        public final Float getWithLogoTextSize() {
            return this.withLogoTextSize;
        }

        public final boolean getWithShadow() {
            return this.withShadow;
        }

        public final void setAlpha(float f) {
            this.alpha = f;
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

        public final void setCoordinateArray(List<Float> list) {
            this.coordinateArray = list;
        }

        public final void setDarkAlpha(Float f) {
            this.darkAlpha = f;
        }

        public final void setDarkColor(String str) {
            this.darkColor = str;
        }

        public final void setDefaultTextSize(Float f) {
            this.defaultTextSize = f;
        }

        public final void setFont(String str) {
            this.font = str;
        }

        public final void setFontFileType(int i) {
            this.fontFileType = i;
        }

        public final void setFontName(String str) {
            this.fontName = str;
        }

        public final void setFontType(int i) {
            this.fontType = i;
        }

        public final void setFontWeight(int i) {
            this.fontWeight = i;
        }

        public final void setFontWeightXpan(int i) {
            this.fontWeightXpan = i;
        }

        public final void setGradientType(int i) {
            this.gradientType = i;
        }

        public final void setLargeModelLength(Integer num) {
            this.largeModelLength = num;
        }

        public final void setLargeModelTextSize(Float f) {
            this.largeModelTextSize = f;
        }

        public final void setLetterSpacing(float f) {
            this.letterSpacing = f;
        }

        public final void setLetterSpacingXpan(float f) {
            this.letterSpacingXpan = f;
        }

        public final void setLightAlpha(Float f) {
            this.lightAlpha = f;
        }

        public final void setLightColor(String str) {
            this.lightColor = str;
        }

        public final void setLineHeight(float f) {
            this.lineHeight = f;
        }

        public final void setLineHeightXpan(float f) {
            this.lineHeightXpan = f;
        }

        public final void setLongContentTextSize(Float f) {
            this.longContentTextSize = f;
        }

        public final void setLongTextLengthThreshold(Integer num) {
            this.longTextLengthThreshold = num;
        }

        public final void setMd5(String str) {
            this.md5 = str;
        }

        public final void setNoLogoTextSize(Float f) {
            this.noLogoTextSize = f;
        }

        public final void setShadowColor(String str) {
            this.shadowColor = str;
        }

        public final void setShadowValues(List<Double> list) {
            this.shadowValues = list;
        }

        public final void setTextSize(float f) {
            this.textSize = f;
        }

        public final void setTextSizeXpan(float f) {
            this.textSizeXpan = f;
        }

        public final void setThemeColors(JsonObject jsonObject) {
            this.themeColors = jsonObject;
        }

        public final void setTtcIndex(int i) {
            this.ttcIndex = i;
        }

        public final void setWithLogoTextSize(Float f) {
            this.withLogoTextSize = f;
        }

        public final void setWithShadow(boolean z) {
            this.withShadow = z;
        }

        public String toString() {
            return "ElementPaint(fontType=" + this.fontType + ", font=" + this.font + ", fontName=" + this.fontName + ", md5=" + this.md5 + ", fontFileType=" + this.fontFileType + ", ttcIndex=" + this.ttcIndex + ", fontWeight=" + this.fontWeight + ", textSize=" + this.textSize + ", alpha=" + this.alpha + ", letterSpacing=" + this.letterSpacing + ", lineHeight=" + this.lineHeight + ", gradientType=" + this.gradientType + ", colors=" + this.colors + ", colorsP3=" + this.colorsP3 + ", colorPositions=" + this.colorPositions + ", coordinateArray=" + this.coordinateArray + ", withShadow=" + this.withShadow + ", shadowValues=" + this.shadowValues + ", shadowColor=" + this.shadowColor + ", largeModelTextSize=" + this.largeModelTextSize + ", largeModelLength=" + this.largeModelLength + ", fontWeightXpan=" + this.fontWeightXpan + ", textSizeXpan=" + this.textSizeXpan + ", letterSpacingXpan=" + this.letterSpacingXpan + ", lineHeightXpan=" + this.lineHeightXpan + ", xpanMaxScale=" + this.xpanMaxScale + ", xpanMinScale=" + this.xpanMinScale + ')';
        }

        public static /* synthetic */ void getFontFileType$annotations() {
        }

        public static /* synthetic */ void getFontType$annotations() {
        }

        public static /* synthetic */ void getGradientType$annotations() {
        }
    }

    /* compiled from: WatermarkElement.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010+\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000e\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR\u001a\u0010%\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\bR\u001e\u0010(\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 ¨\u0006,"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement$ElementPosition;", "", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement;)V", "bottomMargin", "", "getBottomMargin", "()F", "setBottomMargin", "(F)V", "gravity", "", "getGravity$annotations", "()V", MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY, "getLayoutGravity$annotations", "getLayoutGravity", "()Ljava/lang/String;", "setLayoutGravity", "(Ljava/lang/String;)V", MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY_ENABLE, "", "getLayoutGravityEnable", "()Z", "setLayoutGravityEnable", "(Z)V", "leftMargin", "getLeftMargin", "setLeftMargin", "noLogoBottomMargin", "getNoLogoBottomMargin", "()Ljava/lang/Float;", "setNoLogoBottomMargin", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "rightMargin", "getRightMargin", "setRightMargin", "topMargin", "getTopMargin", "setTopMargin", "withLogoBottomMargin", "getWithLogoBottomMargin", "setWithLogoBottomMargin", "toString", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public final class ElementPosition {
        private float bottomMargin;
        private String gravity;
        private String layoutGravity;
        private boolean layoutGravityEnable = true;
        private float leftMargin;
        private Float noLogoBottomMargin;
        private float rightMargin;
        private float topMargin;
        private Float withLogoBottomMargin;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public ElementPosition() {
        }

        public final float getBottomMargin() {
            return this.bottomMargin;
        }

        public final String getLayoutGravity() {
            return this.layoutGravity;
        }

        public final boolean getLayoutGravityEnable() {
            return this.layoutGravityEnable;
        }

        public final float getLeftMargin() {
            return this.leftMargin;
        }

        public final Float getNoLogoBottomMargin() {
            return this.noLogoBottomMargin;
        }

        public final float getRightMargin() {
            return this.rightMargin;
        }

        public final float getTopMargin() {
            return this.topMargin;
        }

        public final Float getWithLogoBottomMargin() {
            return this.withLogoBottomMargin;
        }

        public final void setBottomMargin(float f) {
            this.bottomMargin = f;
        }

        public final void setLayoutGravity(String str) {
            this.layoutGravity = str;
        }

        public final void setLayoutGravityEnable(boolean z) {
            this.layoutGravityEnable = z;
        }

        public final void setLeftMargin(float f) {
            this.leftMargin = f;
        }

        public final void setNoLogoBottomMargin(Float f) {
            this.noLogoBottomMargin = f;
        }

        public final void setRightMargin(float f) {
            this.rightMargin = f;
        }

        public final void setTopMargin(float f) {
            this.topMargin = f;
        }

        public final void setWithLogoBottomMargin(Float f) {
            this.withLogoBottomMargin = f;
        }

        public String toString() {
            return "ElementPosition(layoutGravity=" + this.layoutGravity + ", layoutGravityEnable=" + this.layoutGravityEnable + ", gravity=" + this.gravity + ", leftMargin=" + this.leftMargin + ", topMargin=" + this.topMargin + ", rightMargin=" + this.rightMargin + ", bottomMargin=" + this.bottomMargin + ", withLogoBottomMargin=" + this.withLogoBottomMargin + ", noLogoBottomMargin=" + this.noLogoBottomMargin + ')';
        }

        private static /* synthetic */ void getGravity$annotations() {
        }

        public static /* synthetic */ void getLayoutGravity$annotations() {
        }
    }

    public static /* synthetic */ void getInnerLayout$annotations() {
    }

    public static /* synthetic */ void getSpaceUse$annotations() {
    }
}
