package com.baidu.platform.comapi.bmsdk.xmlui;

import android.graphics.Color;
import android.text.TextUtils;
import com.baidu.platform.comapi.bmsdk.style.BmGuessResource;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;
import com.baidu.platform.comapi.bmsdk.ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.ui.BmFrameLayout;
import com.baidu.platform.comapi.bmsdk.ui.BmGroupUI;
import com.baidu.platform.comapi.bmsdk.ui.BmHorizontalLayout;
import com.baidu.platform.comapi.bmsdk.ui.BmImageUI;
import com.baidu.platform.comapi.bmsdk.ui.BmLabelUI;
import com.baidu.platform.comapi.bmsdk.ui.BmRichView;
import com.baidu.platform.comapi.bmsdk.ui.BmVerticalLayout;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.platform.usercenter.sdk.AcCheckUpgradeUtil;
import kotlinx.coroutines.DebugKt;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* compiled from: BmLayoutBuilder.java */
/* loaded from: classes.dex */
public class a {
    private BmImageUI c(Node node) {
        BmImageUI bmImageUI = new BmImageUI();
        if (node.getAttributes() != null) {
            a(bmImageUI, node);
        }
        return bmImageUI;
    }

    private BmLabelUI d(Node node) {
        BmLabelUI bmLabelUI = new BmLabelUI();
        if (node.getAttributes() != null) {
            a(bmLabelUI, node);
        }
        return bmLabelUI;
    }

    private BmVerticalLayout e(Node node) {
        BmVerticalLayout bmVerticalLayout = new BmVerticalLayout();
        if (node.getAttributes() != null) {
            a(bmVerticalLayout, node);
        }
        return bmVerticalLayout;
    }

    public BmRichView a(Document document) {
        BmBaseUI b = b(document);
        if (b == null) {
            return null;
        }
        BmRichView bmRichView = new BmRichView();
        bmRichView.a(b);
        return bmRichView;
    }

    public BmBaseUI b(Document document) {
        if (document != null) {
            return a(document.getDocumentElement(), (BmGroupUI) null);
        }
        return null;
    }

    public final BmBaseUI f(Node node) {
        String nodeName = node.getNodeName();
        nodeName.getClass();
        char c = 65535;
        switch (nodeName.hashCode()) {
            case -1673975200:
                if (nodeName.equals("VerticalLayout")) {
                    c = 0;
                    break;
                }
                break;
            case 73174740:
                if (nodeName.equals("Label")) {
                    c = 1;
                    break;
                }
                break;
            case 1125864064:
                if (nodeName.equals("ImageView")) {
                    c = 2;
                    break;
                }
                break;
            case 1310765783:
                if (nodeName.equals("FrameLayout")) {
                    c = 3;
                    break;
                }
                break;
            case 1690373262:
                if (nodeName.equals("HorizontalLayout")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return e(node);
            case 1:
                return d(node);
            case 2:
                return c(node);
            case 3:
                return a(node);
            case 4:
                return b(node);
            default:
                return null;
        }
    }

    private BmHorizontalLayout b(Node node) {
        BmHorizontalLayout bmHorizontalLayout = new BmHorizontalLayout();
        if (node.getAttributes() != null) {
            a(bmHorizontalLayout, node);
        }
        return bmHorizontalLayout;
    }

    private BmBaseUI a(Node node, BmGroupUI bmGroupUI) {
        BmBaseUI bmBaseUI = null;
        if (node == null) {
            return null;
        }
        for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            BmBaseUI f = f(firstChild);
            if (f != null) {
                if (firstChild.hasChildNodes()) {
                    a(firstChild, (BmGroupUI) f);
                }
                if ((bmGroupUI == null || bmGroupUI.a(f)) && bmBaseUI == null) {
                    bmBaseUI = f;
                }
            }
        }
        return bmBaseUI;
    }

    private BmFrameLayout a(Node node) {
        BmFrameLayout bmFrameLayout = new BmFrameLayout();
        if (node.getAttributes() != null) {
            a(bmFrameLayout, node);
        }
        return bmFrameLayout;
    }

    private void a(BmBaseUI bmBaseUI, String str, String str2) {
        if ("name".equals(str)) {
            bmBaseUI.setName(str2);
        } else if (TriggerEvent.NOTIFICATION_TAG.equals(str)) {
            bmBaseUI.setTag(str2);
        } else if (!"bkImage".equals(str)) {
            int i = 0;
            if ("bkColor".equals(str)) {
                if (str2.charAt(0) == '#') {
                    bmBaseUI.b(Color.parseColor(str2));
                } else {
                    bmBaseUI.b(Integer.parseInt(str2));
                }
            } else if ("bkColorL".equals(str)) {
                if (str2.charAt(0) == '#') {
                    bmBaseUI.c(Color.parseColor(str2));
                } else {
                    bmBaseUI.c(Integer.parseInt(str2));
                }
            } else if ("bkColorR".equals(str)) {
                if (str2.charAt(0) == '#') {
                    bmBaseUI.d(Color.parseColor(str2));
                } else {
                    bmBaseUI.d(Integer.parseInt(str2));
                }
            } else if ("width".equals(str)) {
                if (DebugKt.DEBUG_PROPERTY_VALUE_AUTO.equals(str2)) {
                    bmBaseUI.i(-2);
                } else {
                    bmBaseUI.i(Integer.parseInt(str2));
                }
            } else if ("height".equals(str)) {
                if (DebugKt.DEBUG_PROPERTY_VALUE_AUTO.equals(str2)) {
                    bmBaseUI.f(-2);
                } else {
                    bmBaseUI.f(Integer.parseInt(str2));
                }
            } else if ("clickAction".equals(str)) {
                if (!TextUtils.isEmpty(str2)) {
                    bmBaseUI.a(str2);
                    bmBaseUI.a(true);
                }
            } else if ("padding".equals(str)) {
                String[] split = str2.split(",");
                if (split != null && split.length == 4) {
                    bmBaseUI.b(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), Integer.parseInt(split[3]));
                }
            } else if ("margin".equals(str)) {
                String[] split2 = str2.split(",");
                if (split2 != null && split2.length == 4) {
                    bmBaseUI.a(Integer.parseInt(split2[0]), Integer.parseInt(split2[1]), Integer.parseInt(split2[2]), Integer.parseInt(split2[3]));
                }
            } else if ("visibility".equals(str)) {
                if ("visible".equals(str2)) {
                    bmBaseUI.h(1);
                } else if ("gone".equals(str2)) {
                    bmBaseUI.h(4);
                } else if ("invisible".equals(str2)) {
                    bmBaseUI.h(1);
                }
            } else if ("vcenterInparent".equals(str)) {
                if (GalleryOpenProvider.STRING_TRUE.equals(str2)) {
                    bmBaseUI.e(32);
                }
            } else if (MasterWatermarkJsonReader.ElementChild.WEIGHT.equals(str)) {
                bmBaseUI.g(Integer.parseInt(str2));
            } else if ("alignParent".equals(str)) {
                String[] split3 = str2.split("\\|");
                if (split3 != null && split3.length > 0) {
                    int length = split3.length;
                    int i2 = 0;
                    while (i < length) {
                        String str3 = split3[i];
                        if (str3.contains("left")) {
                            i2 |= 1;
                        } else if (str3.contains("right")) {
                            i2 |= 4;
                        } else if (str3.contains(GalleryOpenProvider.ALBUM_TAG_TOP)) {
                            i2 |= 2;
                        } else if (str3.contains(GalleryOpenProvider.ALBUM_TAG_BOTTOM)) {
                            i2 |= 8;
                        } else if (str3.contains("hcenter")) {
                            i2 |= 16;
                        } else if (str3.contains("vcenter")) {
                            i2 |= 32;
                        } else if (str3.contains("center")) {
                            i2 |= 48;
                        }
                        i++;
                    }
                    i = i2;
                }
                bmBaseUI.a(i);
            } else {
                "trim".equals(str);
            }
        } else if (!TextUtils.isEmpty(str2)) {
            bmBaseUI.a(new BmGuessResource(str2));
        }
    }

    private void a(BmLabelUI bmLabelUI, Node node) {
        NamedNodeMap attributes = node.getAttributes();
        int length = attributes.getLength();
        BmTextStyle bmTextStyle = new BmTextStyle();
        for (int i = 0; i < length; i++) {
            Node item = attributes.item(i);
            String nodeName = item.getNodeName();
            String nodeValue = item.getNodeValue();
            if (!TextUtils.isEmpty(nodeName) && !TextUtils.isEmpty(nodeValue)) {
                if ("text".equals(nodeName)) {
                    bmLabelUI.b(nodeValue);
                } else if ("maxLines".equals(nodeName)) {
                    bmLabelUI.j(Integer.parseInt(nodeValue));
                } else if (TtmlNode.ATTR_TTS_FONT_SIZE.equals(nodeName)) {
                    bmTextStyle.e(Integer.parseInt(nodeValue));
                } else if ("fontOption".equals(nodeName)) {
                    if (AcCheckUpgradeUtil.TYPE_NORMAL.equals(nodeValue)) {
                        bmTextStyle.c(0);
                    } else if (TtmlNode.BOLD.equals(nodeValue)) {
                        bmTextStyle.c(1);
                    } else if ("italic".equals(nodeValue)) {
                        bmTextStyle.c(2);
                    }
                } else if ("textColor".equals(nodeName)) {
                    if (nodeValue.charAt(0) == '#') {
                        bmTextStyle.d(Color.parseColor(nodeValue));
                    } else {
                        bmTextStyle.d(Integer.parseInt(nodeValue));
                    }
                } else if ("borderColor".equals(nodeName)) {
                    if (nodeValue.charAt(0) == '#') {
                        bmTextStyle.a(Color.parseColor(nodeValue));
                    } else {
                        bmTextStyle.a(Integer.parseInt(nodeValue));
                    }
                } else if ("borderWidth".equals(nodeName)) {
                    bmTextStyle.b(Integer.parseInt(nodeValue));
                } else if (!"gravity".equals(nodeName)) {
                    a(bmLabelUI, nodeName, nodeValue);
                } else if ("left".equals(nodeValue)) {
                    bmLabelUI.e(1);
                } else if ("right".equals(nodeValue)) {
                    bmLabelUI.e(4);
                } else if ("hcenter".equals(nodeValue)) {
                    bmLabelUI.e(16);
                } else if (GalleryOpenProvider.ALBUM_TAG_TOP.equals(nodeValue)) {
                    bmLabelUI.e(2);
                } else if (GalleryOpenProvider.ALBUM_TAG_BOTTOM.equals(nodeValue)) {
                    bmLabelUI.e(8);
                } else if ("vcenter".equals(nodeValue)) {
                    bmLabelUI.e(32);
                } else if ("bottom|hcenter".equals(nodeValue)) {
                    bmLabelUI.e(24);
                } else if ("center".equals(nodeValue)) {
                    bmLabelUI.e(48);
                }
            }
        }
        bmLabelUI.a(bmTextStyle);
    }

    private void a(BmImageUI bmImageUI, Node node) {
        NamedNodeMap attributes = node.getAttributes();
        int length = attributes.getLength();
        for (int i = 0; i < length; i++) {
            Node item = attributes.item(i);
            String nodeName = item.getNodeName();
            String nodeValue = item.getNodeValue();
            if (!TextUtils.isEmpty(nodeName) && !TextUtils.isEmpty(nodeValue)) {
                if ("frImage".equals(nodeName)) {
                    if (!TextUtils.isEmpty(nodeValue)) {
                        bmImageUI.b(new BmGuessResource(nodeValue));
                    }
                } else if (!"mask".equals(nodeName)) {
                    a(bmImageUI, nodeName, nodeValue);
                } else if (!TextUtils.isEmpty(nodeValue)) {
                    bmImageUI.c(new BmGuessResource(nodeValue));
                }
            }
        }
    }

    private void a(BmVerticalLayout bmVerticalLayout, Node node) {
        NamedNodeMap attributes = node.getAttributes();
        int length = attributes.getLength();
        for (int i = 0; i < length; i++) {
            Node item = attributes.item(i);
            String nodeName = item.getNodeName();
            String nodeValue = item.getNodeValue();
            if (!TextUtils.isEmpty(nodeName) && !TextUtils.isEmpty(nodeValue)) {
                if (!"gravity".equals(nodeName) && !"childhalign".equals(nodeName)) {
                    a(bmVerticalLayout, nodeName, nodeValue);
                } else if ("left".equals(nodeValue)) {
                    bmVerticalLayout.e(1);
                } else if ("right".equals(nodeValue)) {
                    bmVerticalLayout.e(4);
                } else if ("hcenter".equals(nodeValue)) {
                    bmVerticalLayout.e(16);
                }
            }
        }
    }

    private void a(BmHorizontalLayout bmHorizontalLayout, Node node) {
        NamedNodeMap attributes = node.getAttributes();
        int length = attributes.getLength();
        for (int i = 0; i < length; i++) {
            Node item = attributes.item(i);
            String nodeName = item.getNodeName();
            String nodeValue = item.getNodeValue();
            if (!TextUtils.isEmpty(nodeName) && !TextUtils.isEmpty(nodeValue)) {
                if (!"gravity".equals(nodeName) && !"childvalign".equals(nodeName)) {
                    a(bmHorizontalLayout, nodeName, nodeValue);
                } else if (GalleryOpenProvider.ALBUM_TAG_TOP.equals(nodeValue)) {
                    bmHorizontalLayout.e(2);
                } else if (GalleryOpenProvider.ALBUM_TAG_BOTTOM.equals(nodeValue)) {
                    bmHorizontalLayout.e(8);
                } else if ("vcenter".equals(nodeValue)) {
                    bmHorizontalLayout.e(32);
                }
            }
        }
    }

    private void a(BmFrameLayout bmFrameLayout, Node node) {
        NamedNodeMap attributes = node.getAttributes();
        int length = attributes.getLength();
        for (int i = 0; i < length; i++) {
            Node item = attributes.item(i);
            String nodeName = item.getNodeName();
            String nodeValue = item.getNodeValue();
            if (!TextUtils.isEmpty(nodeName) && !TextUtils.isEmpty(nodeValue)) {
                if (!"gravity".equals(nodeName) && !"childalign".equals(nodeName)) {
                    a(bmFrameLayout, nodeName, nodeValue);
                } else if ("left".equals(nodeValue)) {
                    bmFrameLayout.e(1);
                } else if ("right".equals(nodeValue)) {
                    bmFrameLayout.e(4);
                } else if ("center".equals(nodeValue)) {
                    bmFrameLayout.e(48);
                } else if ("hcenter".equals(nodeValue)) {
                    bmFrameLayout.e(16);
                } else if (GalleryOpenProvider.ALBUM_TAG_TOP.equals(nodeValue)) {
                    bmFrameLayout.e(2);
                } else if (GalleryOpenProvider.ALBUM_TAG_BOTTOM.equals(nodeValue)) {
                    bmFrameLayout.e(8);
                } else if ("vcenter".equals(nodeValue)) {
                    bmFrameLayout.e(32);
                } else if ("bottom|hcenter".equals(nodeValue)) {
                    bmFrameLayout.e(24);
                }
            }
        }
    }
}
