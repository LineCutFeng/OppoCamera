package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard;

import android.text.TextUtils;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.reb;
import com.oplus.aiunit.vision.tj4;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.io.ByteArrayInputStream;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* loaded from: classes11.dex */
public class MeicamBackgroundStoryboard extends BaseStoryBoardVideoClipEffect {
    private static final long CLIP_DURATION = 86400000;
    private static final float DEFAULT_STRENGTH = 100.0f;
    private static final float DEGREE_NINETY = 90.0f;
    private static final float FLOAT_DEFAULT_SCALE_VALUE = 1.0f;
    private static final float FLOAT_DEFAULT_VALUE = 0.0f;
    private static final float FLOAT_ONE = 1.0f;
    public static final String JSON_TYPE_NAME = "background";
    private static final int NUMBER_FOUR = 4;
    private static final int NUMBER_ONE = 1;
    private static final int NUMBER_THREE = 3;
    private static final int NUMBER_TOW = 2;
    private static final String SOURCE_FILE_PATH = "effectDefaultBackgroundColor.png";
    private static final String STORYBOARD_FILE_PATH = "bg/backgroundImage.xml";
    private static final float STRENGTH_RATIO = 0.5f;
    private static final String TAG = "MeicamBackgroundStoryboard";
    private float mBlurStrength;
    private int mSubType = -1;
    private int mIndex = -1;

    public MeicamBackgroundStoryboard() {
        super(null, 0, null, 0.0f, 0, null);
        this.mEffectType = 1;
        this.mClassType = JSON_TYPE_NAME;
        this.mStrength = 1.0f;
        setLocalFloatValue("Scale X", 1.0f);
        setLocalFloatValue("Scale Y", 1.0f);
        setLocalFloatValue("Trans X", 0.0f);
        setLocalFloatValue("Trans Y", 0.0f);
        setLocalFloatValue("Rotation", 0.0f);
    }

    private void addKeyValue(Map<String, String> map, String str, String str2) {
        Float f = this.mLocalFloatParams.get(str);
        if (f != null) {
            map.put(str2, String.valueOf(f));
        }
    }

    private BaseVideoClipEffect buildBlurEffect(String str, float f, int i, int i2, int i3, int i4, int i5, boolean z) {
        String str2;
        Element element;
        this.mBlurStrength = f * 0.5f;
        setStringValue("Resource Dir", str);
        if (z) {
            List<BaseVideoClipEffect> list = this.mSubEffectList;
            if (list == null || list.size() <= 1) {
                String stringValue = getStringValue("Description String");
                Map<String, String> blurTransData = getBlurTransData(i, i2, i3, i4, i5);
                float f2 = this.mBlurStrength;
                int i6 = reb.f9398a;
                String str3 = "";
                if (!TextUtils.isEmpty(stringValue)) {
                    DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
                    try {
                        StringWriter stringWriter = new StringWriter();
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(stringValue.getBytes(StandardCharsets.UTF_8));
                        Document parse = newInstance.newDocumentBuilder().parse(byteArrayInputStream);
                        NodeList elementsByTagName = parse.getElementsByTagName("storyboard");
                        if (elementsByTagName.getLength() > 0) {
                            Node item = elementsByTagName.item(0);
                            if (item instanceof Element) {
                                ((Element) item).setAttribute("sceneWidth", String.valueOf(i));
                                ((Element) item).setAttribute("sceneHeight", String.valueOf(i2));
                            }
                        }
                        NodeList elementsByTagName2 = parse.getElementsByTagName("trackGroup");
                        Element element2 = null;
                        if (elementsByTagName2.getLength() <= 0 || !(elementsByTagName2.item(0) instanceof Element)) {
                            element = null;
                        } else {
                            element = (Element) elementsByTagName2.item(0);
                        }
                        NodeList elementsByTagName3 = parse.getElementsByTagName(FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
                        for (int i7 = 0; i7 < elementsByTagName3.getLength(); i7++) {
                            Node item2 = elementsByTagName3.item(i7);
                            if (item2 instanceof Element) {
                                if (!TextUtils.equals(((Element) item2).getAttribute("clipDuration"), String.valueOf(1))) {
                                    element2 = (Element) item2;
                                }
                                if (element != null) {
                                    element.removeChild(item2);
                                }
                            }
                        }
                        if (element != null) {
                            reb.c(parse, element, blurTransData, f2);
                            element.appendChild(element2);
                        }
                        TransformerFactory.newInstance().newTransformer().transform(new DOMSource(parse), new StreamResult(stringWriter));
                        str3 = stringWriter.getBuffer().toString();
                        byteArrayInputStream.close();
                        stringWriter.close();
                    } catch (Exception e) {
                        kg8.n("KeyFrameUtil", "updateBlurStrength, error : " + e.getMessage());
                    }
                }
                str2 = str3;
            } else {
                str2 = reb.b(this.mSubEffectList.get(1).getStringValue("Description String"), getBlurTransData(i, i2, i3, i4, i5), this.mBlurStrength);
            }
        } else {
            str2 = StoryBoardUtils.getBlurBackgroundStory(this.mBlurStrength, getClipTransData(), getBlurTransData(i, i2, i3, i4, i5), i, i2);
        }
        setStringValue("Description String", str2);
        return this;
    }

    private BaseVideoClipEffect buildCommonEffect(String str, String str2, int i, int i2, int i3, boolean z) {
        String str3;
        this.mSourceFileName = str2;
        this.mDirPath = str;
        this.mSubType = i3;
        if (tj4.b(this.mSubEffectList)) {
            return buildEffectList(str, str2, i, i2, 86400000, z);
        }
        for (int i4 = 0; i4 < this.mSubEffectList.size(); i4++) {
            BaseVideoClipEffect baseVideoClipEffect = this.mSubEffectList.get(i4);
            if (i4 == 0) {
                str3 = StoryBoardUtils.wrapClip(i, i2, 86400000);
            } else if (i4 != 1) {
                str3 = null;
            } else if (z) {
                str3 = baseVideoClipEffect.getStringValue("Description String");
            } else {
                str3 = StoryBoardUtils.wrapClipTrans(i, i2, getClipTransData(), 86400000);
            }
            reBuildStoryboard(baseVideoClipEffect, str3, str);
        }
        reBuildStoryboard(this, StoryBoardUtils.wrapCommonBackgroundTrans(i, i2, str2, 86400000), str);
        return this;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:(2:74|7)|(6:83|8|68|9|81|10)|(2:12|(12:14|15|(3:77|16|(2:18|(1:23)(2:85|22))(2:86|24))|25|(1:27)|28|30|70|31|66|32|55))|29|30|70|31|66|32|55) */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00ea, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0125, code lost:
        if (r14 != null) goto L_0x00e4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0128, code lost:
        com.oplus.aiunit.vision.kg8.n("KeyFrameUtil", "removeBlurDataFromXml, close error");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect buildEffectList(java.lang.String r19, java.lang.String r20, int r21, int r22, long r23, boolean r25) {
        /*
        // Method dump skipped, instructions count: 369
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard.buildEffectList(java.lang.String, java.lang.String, int, int, long, boolean):com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect");
    }

    private BaseVideoClipEffect buildStoryboard(String str, String str2) {
        MeicamBackgroundStoryboard meicamBackgroundStoryboard = new MeicamBackgroundStoryboard();
        meicamBackgroundStoryboard.setStringValue("Resource Dir", str);
        meicamBackgroundStoryboard.setStringValue("Description String", str2);
        meicamBackgroundStoryboard.setBooleanVal("No Background", true);
        meicamBackgroundStoryboard.setIsMainEffect(false);
        return meicamBackgroundStoryboard;
    }

    private Map<String, String> getBlurRelativeTransData(int i, int i2, int i3, int i4) {
        float f;
        HashMap hashMap = new HashMap();
        float f2 = (float) i3;
        float f3 = (float) i4;
        float f4 = ((float) i) * 1.0f;
        float f5 = (float) i2;
        if ((f2 * 1.0f) / f3 > f4 / f5) {
            f = (f5 * 1.0f) / ((f4 / f2) * f3);
        } else {
            f = f4 / (((f5 * 1.0f) / f3) * f2);
        }
        addKeyValue(hashMap, "Rotation", "rotationZ");
        float floatValue = 1.0f / this.mLocalFloatParams.get("Scale X").floatValue();
        float f6 = f * floatValue;
        hashMap.put("scaleX", String.valueOf(f6));
        hashMap.put("scaleY", String.valueOf(f6));
        hashMap.put(StoryBoardUtils.VALUE_TRANS_X, String.valueOf((-this.mLocalFloatParams.get("Trans X").floatValue()) * floatValue));
        hashMap.put(StoryBoardUtils.VALUE_TRANS_Y, String.valueOf((-this.mLocalFloatParams.get("Trans Y").floatValue()) * floatValue));
        return hashMap;
    }

    private Map<String, String> getBlurTransData(int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        float f;
        float f2;
        double d;
        HashMap hashMap = new HashMap();
        Float f3 = this.mLocalFloatParams.get("Rotation");
        if (i5 == 1 || i5 == 3) {
            i6 = i3;
            i7 = i4;
        } else {
            i7 = i3;
            i6 = i4;
        }
        float f4 = (float) i7;
        float f5 = (float) i6;
        float f6 = (float) i;
        float f7 = f6 * 1.0f;
        float f8 = (float) i2;
        float f9 = f7 / f8;
        if ((f4 * 1.0f) / f5 > f9) {
            f = (f8 * 1.0f) / ((f7 / f4) * f5);
        } else {
            f = f7 / (((f8 * 1.0f) / f5) * f4);
        }
        if (f3 != null) {
            float floatValue = f3.floatValue() - 360.0f;
            if (Math.abs(floatValue) == 90.0f || Math.abs(floatValue) == 270.0f) {
                f2 = f;
                if (i2 > i) {
                    f9 = (f8 * 1.0f) / f6;
                }
            } else {
                float abs = Math.abs(floatValue) % 90.0f;
                f2 = f;
                if (i2 > i) {
                    double radians = Math.toRadians(((double) (90.0f - abs)) - (((Math.atan((double) f9) * 90.0d) * 2.0d) / 3.141592653589793d));
                    double pow = Math.pow((double) f7, 2.0d);
                    d = Math.cos(radians) * (Math.sqrt(Math.pow((double) (f8 * 1.0f), 2.0d) + pow) / ((double) i));
                } else {
                    float f10 = f8 * 1.0f;
                    double radians2 = Math.toRadians(((double) (90.0f - abs)) - (((Math.atan((double) (f10 / f6)) * 90.0d) * 2.0d) / 3.141592653589793d));
                    d = Math.cos(radians2) * (Math.sqrt(Math.pow((double) f10, 2.0d) + Math.pow((double) f7, 2.0d)) / ((double) i2));
                }
                f9 = (float) d;
            }
            float f11 = f9 * f2;
            hashMap.put("scaleX", String.valueOf(f11));
            hashMap.put("scaleY", String.valueOf(f11));
        }
        addKeyValue(hashMap, "Rotation", "rotationZ");
        return hashMap;
    }

    private Map<String, String> getClipTransData() {
        HashMap hashMap = new HashMap();
        addKeyValue(hashMap, "Trans X", StoryBoardUtils.VALUE_TRANS_X);
        addKeyValue(hashMap, "Trans Y", StoryBoardUtils.VALUE_TRANS_Y);
        addKeyValue(hashMap, "Scale X", "scaleX");
        addKeyValue(hashMap, "Scale Y", "scaleY");
        addKeyValue(hashMap, "Rotation", "rotationZ");
        return hashMap;
    }

    public BaseVideoClipEffect buildDefaultList(int i, int i2, long j) {
        return buildCommonEffect("assets:/bg/color", SOURCE_FILE_PATH, i, i2, 1, true);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.BaseStoryBoardVideoClipEffect
    public BaseVideoClipEffect buildEffectParam(String str, String str2, float f, int i, int i2, int i3, int i4, long j, int i5, int i6, boolean z) {
        this.mDirPath = str;
        this.mSourceFileName = str2;
        this.mEffectStrength = f;
        this.mSubType = i6;
        if (i6 == 3) {
            return buildBlurEffect(str, f, i, i2, i3, i4, i5, z);
        }
        return buildCommonEffect(str, str2, i, i2, i6, z);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.BaseStoryBoardVideoClipEffect
    public String getBlurDescription(String str, int i, int i2, int i3, int i4, int i5) {
        return reb.b(str, getBlurTransData(i, i2, i3, i4, i5), this.mBlurStrength);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.BaseStoryBoardVideoClipEffect
    public int getIndex() {
        return this.mIndex;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.BaseStoryBoardVideoClipEffect
    public int getSubType() {
        return this.mSubType;
    }

    public void reBuildStoryboard(BaseVideoClipEffect baseVideoClipEffect, String str, String str2) {
        baseVideoClipEffect.setStringValue("Resource Dir", str2);
        baseVideoClipEffect.setStringValue("Description String", str);
        baseVideoClipEffect.setBooleanVal("No Background", true);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.BaseStoryBoardVideoClipEffect
    public void setIndex(int i) {
        this.mIndex = i;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.BaseStoryBoardVideoClipEffect
    public void setSubType(int i) {
        this.mSubType = i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0043 A[RETURN] */
    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, java.lang.Object
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect clone() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r2 = r0.toJson(r5)     // Catch: Exception -> 0x0019
            java.lang.Class r3 = r5.getClass()     // Catch: Exception -> 0x0017
            java.lang.Object r0 = r0.fromJson(r2, r3)     // Catch: Exception -> 0x0017
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect r0 = (com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect) r0     // Catch: Exception -> 0x0017
            r1 = r0
            goto L_0x0033
        L_0x0017:
            r0 = move-exception
            goto L_0x001b
        L_0x0019:
            r0 = move-exception
            r2 = r1
        L_0x001b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "clone, json = "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = ", failed:"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "MeicamBackgroundStoryboard"
            com.oplus.aiunit.vision.kg8.o(r3, r2, r0)
        L_0x0033:
            if (r1 != 0) goto L_0x0043
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect r0 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect
            java.lang.String r1 = r5.getName()
            int r5 = r5.getType()
            r0.<init>(r1, r5)
            return r0
        L_0x0043:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard.clone():com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect");
    }
}
