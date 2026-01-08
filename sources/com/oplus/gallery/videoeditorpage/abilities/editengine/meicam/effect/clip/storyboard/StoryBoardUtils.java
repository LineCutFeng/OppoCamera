package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard;

import android.text.TextUtils;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.q2o;
import com.oplus.aiunit.vision.t9n;
import com.oplus.aiunit.vision.tl4;
import com.oplus.aiunit.vision.tmc;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.wdo;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* loaded from: classes11.dex */
public class StoryBoardUtils {
    public static final int ASPECT_RATIO_16_V_9 = 1;
    public static final int ASPECT_RATIO_1_V_1 = 2;
    public static final int ASPECT_RATIO_21_V_9 = 32;
    public static final int ASPECT_RATIO_3_V_4 = 16;
    public static final int ASPECT_RATIO_4_V_3 = 8;
    public static final int ASPECT_RATIO_9_V_16 = 4;
    public static final int ASPECT_RATIO_9_V_21 = 64;
    public static final String ASSETS_PATH_HEAD = "assets:/";
    private static final long CLIP_DURATION = 18000000;
    private static final String FLOAT_LIMIT_NUM = "%.4f";
    public static final int FX_CARTOON_COMPOUND = 2;
    public static final int FX_CARTOON_IN = 0;
    public static final int FX_CARTOON_OUT = 1;
    private static final String FX_FILTER_DIR = "filter";
    private static final float FX_SIZE = 2.25f;
    private static final String FX_STORYBOARD_3D = "Storyboard 3D";
    private static final String NODE_NAME_ANIMATION = "animation";
    private static final String NODE_NAME_CHANGEVALUE = "changeValue";
    private static final String NODE_NAME_CLIPDURATION = "clipDuration";
    private static final String NODE_NAME_CLIPSTART = "clipStart";
    private static final String NODE_NAME_DURATION = "duration";
    private static final String NODE_NAME_EFFECT = "effect";
    private static final String NODE_NAME_LAYER = "layer";
    private static final String NODE_NAME_NONE = "none";
    private static final String NODE_NAME_PARAMSET = "paramSet";
    private static final String NODE_NAME_TIME = "time";
    private static final String NODE_NAME_TRACK = "track";
    private static final String NODE_NAME_TYPE = "type";
    private static final String NODE_NAME_VALUE = "value";
    private static final String NODE_NAME_YES = "yes";
    private static final int NUMBER_HUNDRED = 100;
    private static final int NUMBER_ONE = 1;
    private static final int NUMBER_TEN = 10;
    private static final int NUMBER_THREE = 3;
    private static final int NUMBER_TOW = 2;
    private static final float ONE_SECOND = 1000.0f;
    private static final float ONE_VALUE = 1.0f;
    private static final String SAVE_STORYBOARD_3D_NAME = "result.xml";
    private static final float SIZE_DELTA = 0.1f;
    private static final String STRING_ENCODING = "encoding";
    private static final String STRING_ENCODING_FORMAT = "UTF-8";
    private static final float TIME_SECOND = 1000000.0f;
    public static final String VALUE_RADIUS = "radius";
    public static final String VALUE_ROTATION_Z = "rotationZ";
    public static final String VALUE_SCALE_X = "scaleX";
    public static final String VALUE_SCALE_Y = "scaleY";
    public static final String VALUE_TRACK_TAG = "<track";
    public static final String VALUE_TRANS_X = "transX";
    public static final String VALUE_TRANS_Y = "transY";
    public static final String STRING_ASPECTRATIO_16V9 = "fx.xml";
    public static final String STRING_ASPECTRATIO_1V1 = "fx1v1.xml";
    public static final String STRING_ASPECTRATIO_9V16 = "fx9v16.xml";
    public static final String STRING_ASPECTRATIO_4V3 = "fx4v3.xml";
    public static final String STRING_ASPECTRATIO_3V4 = "fx3v4.xml";
    public static final String STRING_ASPECTRATIO_21V9 = "fx21v9.xml";
    public static final String STRING_ASPECTRATIO_9V21 = "fx9v21.xml";
    private static final AspectRatio[] ASPECT_RATIO_ARRAY = {new AspectRatio(1, STRING_ASPECTRATIO_16V9, 1.7777778f), new AspectRatio(2, STRING_ASPECTRATIO_1V1, 1.0f), new AspectRatio(4, STRING_ASPECTRATIO_9V16, 0.5625f), new AspectRatio(8, STRING_ASPECTRATIO_4V3, 1.3333334f), new AspectRatio(16, STRING_ASPECTRATIO_3V4, 0.75f), new AspectRatio(32, STRING_ASPECTRATIO_21V9, 2.3333333f), new AspectRatio(64, STRING_ASPECTRATIO_9V21, 0.42857143f)};
    private static String TAG = "StoryBoardUtils";

    public static String composeStory(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        int indexOf = str2.indexOf(VALUE_TRACK_TAG);
        StringBuilder sb = new StringBuilder(str2);
        sb.insert(indexOf, str);
        return sb.toString();
    }

    public static String getBlurBackground(float f, Map<String, String> map, int i, int i2) {
        StringBuilder a2 = bl2.a("<track clipDuration=\"1\" clipStart=\"0\" width = \"", i, "\" height = \"", i2, "\" repeat=\"true\" source=\":1\">\n<effect name=\"fastBlur\">\n<param name=\"radius\" value=\"");
        a2.append(f);
        a2.append("\" />\n</effect>\n<effect name=\"transform\">\n<param name=\"scaleX\" value=\"");
        return vdo.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, map.get("scaleX"), "\" />\n<param name=\"scaleY\" value=\"", map, "scaleY"), "\" />\n<param name=\"transX\" value=\"0\" />\n<param name=\"transY\" value=\"0\" />\n<param name=\"rotationZ\" value=\"", map, "rotationZ"), "\" />\n</effect>\n</track>\n");
    }

    public static String getBlurBackgroundNoTrans(float f, Map<String, String> map, int i, int i2) {
        StringBuilder a2 = bl2.a("<track clipDuration=\"1\" clipStart=\"0\"  width = \"", i, "\" height = \"", i2, "\"  repeat=\"true\" source=\":1\">\n<effect name=\"fastBlur\">\n<param name=\"radius\" value=\"");
        a2.append(f);
        a2.append("\" />\n</effect>\n<effect name=\"transform\">\n<param name=\"scaleX\" value=\"");
        return vdo.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, map.get("scaleX"), "\" />\n<param name=\"scaleY\" value=\"", map, "scaleY"), "\" />\n<param name=\"transX\" value=\"", map, VALUE_TRANS_X), "\" />\n<param name=\"transY\" value=\"", map, VALUE_TRANS_Y), "\" />\n<param name=\"rotationZ\" value=\"", map, "rotationZ"), "\" />\n</effect>\n</track>\n");
    }

    public static String getBlurBackgroundStory(float f, Map<String, String> map, Map<String, String> map2, int i, int i2) {
        StringBuilder a2 = bl2.a("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<storyboard sceneHeight=\"", i2, "\" sceneWidth=\"", i, "\">\n<trackGroup>\n<track clipDuration=\"1\" clipStart=\"0\" repeat=\"true\" source=\":1\">\n<effect name=\"fastBlur\">\n<param name=\"radius\" value=\"");
        a2.append(f);
        a2.append("\" />\n</effect>\n<effect name=\"transform\">\n<param name=\"scaleX\" value=\"");
        return vdo.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, map2.get("scaleX"), "\" />\n<param name=\"scaleY\" value=\"", map2, "scaleY"), "\" />\n<param name=\"transX\" value=\"0\" />\n<param name=\"transY\" value=\"0\" />\n<param name=\"rotationZ\" value=\"", map2, "rotationZ"), "\" />\n</effect>\n</track>\n\n<track clipDuration=\"1\" clipStart=\"0\" repeat=\"true\" source=\":1\">\n<effect name=\"transform\">\n<param name=\"scaleX\" value=\"", map, "scaleX"), "\" />\n<param name=\"scaleY\" value=\"", map, "scaleY"), "\" />\n<param name=\"transX\" value=\"", map, VALUE_TRANS_X), "\" />\n<param name=\"transY\" value=\"", map, VALUE_TRANS_Y), "\" />\n<param name=\"rotationZ\" value=\"", map, "rotationZ"), "\" />\n</effect>\n</track>\n</trackGroup>\n</storyboard>");
    }

    public static String getClipTransData(Map<String, String> map, int i, int i2) {
        StringBuilder a2 = bl2.a("<track clipDuration=\"1\" clipStart=\"0\" width = \" ", i, "\" height = \"", i2, "\"  repeat=\"true\" source=\":1\">\n<effect name=\"transform\">\n<param name=\"scaleX\" value=\"");
        return vdo.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, map.get("scaleX"), "\" />\n<param name=\"scaleY\" value=\"", map, "scaleY"), "\" />\n<param name=\"rotationZ\" value=\"", map, "rotationZ"), "\" />\n<param name=\"transX\" value=\"", map, VALUE_TRANS_X), "\" />\n<param name=\"transY\" value=\"", map, VALUE_TRANS_Y), "\" />\n</effect>\n</track>\n");
    }

    public static String getClipTransStory(Map<String, String> map, int i, int i2) {
        StringBuilder a2 = bl2.a("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<storyboard sceneHeight=\"", i2, "\" sceneWidth=\"", i, "\">\n<track clipDuration=\"1\" clipStart=\"0\" repeat=\"true\" source=\":1\">\n<effect name=\"transform\">\n<param name=\"scaleX\" value=\"");
        return vdo.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, map.get("scaleX"), "\" />\n<param name=\"scaleY\" value=\"", map, "scaleY"), "\" />\n<param name=\"rotationZ\" value=\"", map, "rotationZ"), "\" />\n<param name=\"transX\" value=\"", map, VALUE_TRANS_X), "\" />\n<param name=\"transY\" value=\"", map, VALUE_TRANS_Y), "\" />\n</effect>\n</track>\n</storyboard>");
    }

    public static String getFilterRatioFilePath(String str, float f) {
        StringBuilder a2 = wdo.a(str);
        a2.append(File.separator);
        a2.append(FX_FILTER_DIR);
        return getRatioFilePath(a2.toString(), f);
    }

    public static String getRatioFilePath(String str, float f) {
        if (TextUtils.isEmpty(str)) {
            kg8.n(TAG, "getFilterFilePath, fileDir is null ");
            return null;
        } else if (str.startsWith(ASSETS_PATH_HEAD)) {
            String timelineAspectRatio = getTimelineAspectRatio(f);
            kg8.d(TAG, "aspectRatio");
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            return vdo.a(sb, File.separator, timelineAspectRatio);
        } else {
            File file = new File(str);
            if (!file.exists() || !file.isDirectory()) {
                kg8.n(TAG, "getRatioFilePath file e");
                return null;
            }
            String[] list = file.list();
            if (list == null || list.length <= 0) {
                kg8.n(TAG, "getXmlFilePath, dirFile has no child file");
                return null;
            }
            String timelineAspectRatio2 = getTimelineAspectRatio(f);
            if (TextUtils.isEmpty(timelineAspectRatio2)) {
                kg8.n(TAG, "getFilterFilePath, no cartoon fx file for this ratio ");
                return null;
            }
            for (String str2 : list) {
                if (str2.contains(timelineAspectRatio2)) {
                    return vdo.a(wdo.a(str), File.separator, str2);
                }
            }
            return null;
        }
    }

    public static String getStoryboardData(boolean z, String str, long j, int i, float f) {
        if (z) {
            return split3DXmlFile(str, j, i, f);
        }
        return splitXmlFile(str, j, i, f);
    }

    public static String getTimelineAspectRatio(final float f) {
        List asList = Arrays.asList(ASPECT_RATIO_ARRAY);
        Collections.sort(asList, new Comparator<AspectRatio>() { // from class: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils.1
            public int compare(AspectRatio aspectRatio, AspectRatio aspectRatio2) {
                if (Math.abs(f - aspectRatio.getAspectRatioSize()) - Math.abs(f - aspectRatio2.getAspectRatioSize()) > 0.0f) {
                    return 1;
                }
                return Math.abs(f - aspectRatio.getAspectRatioSize()) - Math.abs(f - aspectRatio2.getAspectRatioSize()) < 0.0f ? -1 : 0;
            }
        });
        return ((AspectRatio) asList.get(0)).getAspectRatioXml();
    }

    public static boolean isStoryboard3d(String str) {
        Exception e;
        DocumentBuilder newDocumentBuilder;
        FileInputStream fileInputStream;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            FileInputStream fileInputStream2 = null;
            try {
                newDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                fileInputStream = new FileInputStream(new File(str));
            } catch (Exception e2) {
                e = e2;
            }
            try {
                Element documentElement = newDocumentBuilder.parse(fileInputStream).getDocumentElement();
                if (!TextUtils.isEmpty(documentElement.getTagName())) {
                    if (TextUtils.equals(FX_STORYBOARD_3D.toLowerCase().replaceAll("\\s*", ""), documentElement.getTagName())) {
                        t9n.c(fileInputStream);
                        return true;
                    }
                }
                t9n.c(fileInputStream);
                return false;
            } catch (Exception e3) {
                e = e3;
                fileInputStream2 = fileInputStream;
                String str2 = TAG;
                kg8.n(str2, "isStoryboard3d, error : " + e.getMessage());
                t9n.c(fileInputStream2);
                return false;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        th = th2;
        t9n.c(fileInputStream);
        throw th;
    }

    private static Boolean setNoneLayerOpacity(Node node, NodeList nodeList, int i, float f) {
        NamedNodeMap attributes = node.getParentNode().getParentNode().getAttributes();
        if (attributes.getLength() <= 0 || attributes.getNamedItem("type") == null || !TextUtils.equals(attributes.getNamedItem("type").getNodeValue(), "none")) {
            return Boolean.FALSE;
        }
        setOpacity(nodeList, i, f);
        return Boolean.TRUE;
    }

    private static Boolean setNoneTransformOpacity(Node node, NodeList nodeList, int i, float f) {
        NamedNodeMap attributes = node.getParentNode().getAttributes();
        if (attributes.getLength() >= 2) {
            Node item = attributes.item(0);
            Node item2 = attributes.item(1);
            if (item != null && item2 != null && TextUtils.equals(item.getNodeValue(), "transform") && TextUtils.equals(item2.getNodeName(), "type") && TextUtils.equals(item2.getNodeValue(), "none")) {
                setOpacity(nodeList, i, f);
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    private static void setOpacity(NodeList nodeList, int i, float f) {
        double d;
        double d2 = 0.0d;
        for (int i2 = 0; i2 < nodeList.getLength(); i2++) {
            Node item = nodeList.item(i2);
            if (item instanceof Element) {
                NamedNodeMap attributes = item.getAttributes();
                for (int i3 = 0; i3 < attributes.getLength(); i3++) {
                    Node item2 = attributes.item(i3);
                    if (NODE_NAME_TIME.equals(item2.getNodeName())) {
                        double parseInt = (double) Integer.parseInt(item2.getNodeValue());
                        if (d2 < parseInt) {
                            d2 = parseInt;
                        }
                    }
                }
            }
        }
        for (int i4 = 0; i4 < nodeList.getLength(); i4++) {
            Node item3 = nodeList.item(i4);
            if (item3 instanceof Element) {
                NamedNodeMap attributes2 = item3.getAttributes();
                for (int i5 = 0; i5 < attributes2.getLength(); i5++) {
                    Node item4 = attributes2.item(i5);
                    if (NODE_NAME_TIME.equals(item4.getNodeName()) && i != 1) {
                        String nodeValue = item4.getNodeValue();
                        if (i == 0 || i == 2) {
                            if (i4 == 1) {
                                d = (((double) f) * d2) - 1.0d;
                            } else {
                                d = ((double) f) * d2;
                            }
                            nodeValue = String.valueOf((int) d);
                        }
                        item4.setNodeValue(nodeValue);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:167:0x040c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x040d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String split3DXmlFile(java.lang.String r36, long r37, int r39, float r40) {
        /*
        // Method dump skipped, instructions count: 1150
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils.split3DXmlFile(java.lang.String, long, int, float):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:158:0x03cf A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x03d0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String splitXmlFile(java.lang.String r30, long r31, int r33, float r34) {
        /*
        // Method dump skipped, instructions count: 1044
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils.splitXmlFile(java.lang.String, long, int, float):java.lang.String");
    }

    public static String wrapClip(int i, int i2, long j) {
        return tmc.a(bl2.a("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<storyboard sceneWidth=\"", i, "\" sceneHeight=\"", i2, "\">\n\t<track source=\":1\" clipStart=\"0\" repeat=\"true\" clipDuration=\""), j, "\"/>\n</storyboard>");
    }

    public static String wrapClipTrans(int i, int i2, Map<String, String> map, long j) {
        StringBuilder a2 = bl2.a("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<storyboard sceneWidth=\"", i, "\" sceneHeight=\"", i2, "\">\n\t<track source=\":1\" clipStart=\"0\"  clipDuration=\"");
        a2.append(j);
        a2.append("\">\n\t\t<effect name=\"transform\">\n\t\t\t<param name=\"anchorX\" value=\"0\"/>\n\t\t\t<param name=\"anchorY\" value=\"0\"/>\n\t\t\t<param name=\"scaleX\" value=\"");
        return vdo.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, (String) tl4.a(a2, map.get("scaleX"), "\"/>\n\t\t\t<param name=\"scaleY\" value=\"", map, "scaleY"), "\"/>\n\t\t\t<param name=\"rotationZ\" value=\"", map, "rotationZ"), "\"/>\n\t\t\t<param name=\"transX\" value=\"", map, VALUE_TRANS_X), "\"/>\n\t\t\t<param name=\"transY\" value=\"", map, VALUE_TRANS_Y), "\"/>\n\t\t</effect>\n\t</track>\n</storyboard>");
    }

    public static String wrapCommonBackgroundTrans(int i, int i2, String str, long j) {
        int i3;
        if (i < i2) {
            i3 = i2;
        } else {
            i3 = i;
        }
        StringBuilder a2 = bl2.a("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<storyboard sceneWidth=\"", i, "\" sceneHeight=\"", i2, "\">\n\t<track source=\"");
        q2o.a(a2, str, "\" width=\"", i3, "\" height=\"");
        a2.append(i3);
        a2.append("\" clipStart=\"0\" repeat=\"true\" clipDuration=\"1\"/>\n\t<track source=\":1\" clipStart=\"0\" clipDuration=\"");
        a2.append(j);
        a2.append("\"/>\n</storyboard>");
        return a2.toString();
    }
}
