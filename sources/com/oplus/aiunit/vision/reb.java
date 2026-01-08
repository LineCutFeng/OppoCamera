package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Pair;
import com.meicam.sdk.NvsFxDescription;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* compiled from: KeyFrameUtil.java */
/* loaded from: classes11.dex */
public final class reb {

    /* renamed from: a  reason: collision with root package name */
    public static final int f9398a = (int) zt4.f13129a.getResources().getDimension(R$dimen.editor_key_frame_half_width);
    public static final int b = (int) zt4.f13129a.getResources().getDimension(R$dimen.editor_key_frame_select_right_space);

    public static void a(Document document, Element element, String str, long j, float f, long j2, float f2) {
        Element element2;
        NodeList childNodes = element.getChildNodes();
        int i = 0;
        while (true) {
            if (i >= childNodes.getLength()) {
                element2 = null;
                break;
            }
            Node item = childNodes.item(i);
            if (item instanceof Element) {
                element2 = (Element) item;
                if (TextUtils.equals(str, element2.getAttribute(NvsFxDescription.ParamInfoObject.PARAM_NAME))) {
                    break;
                }
            }
            i++;
        }
        if (element2 == null) {
            element2 = document.createElement("animation");
            element.appendChild(element2);
            element2.setAttribute(NvsFxDescription.ParamInfoObject.PARAM_NAME, str);
        }
        Element createElement = document.createElement("key");
        element2.appendChild(createElement);
        createElement.setAttribute("time", String.valueOf(j / 1000));
        createElement.setAttribute("value", String.valueOf(f));
        Element createElement2 = document.createElement("key");
        element2.appendChild(createElement2);
        createElement2.setAttribute("time", String.valueOf(j2 / 1000));
        createElement2.setAttribute("value", String.valueOf(f2));
    }

    public static String b(String str, Map<String, String> map, float f) {
        Throwable th;
        String str2;
        ByteArrayInputStream byteArrayInputStream;
        Exception e;
        StringWriter stringWriter;
        Throwable th2;
        ByteArrayInputStream byteArrayInputStream2;
        if (TextUtils.isEmpty(str) || map == null) {
            return str;
        }
        try {
            try {
                DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
                str2 = "";
                byteArrayInputStream = null;
                try {
                    stringWriter = new StringWriter();
                    try {
                        DocumentBuilder newDocumentBuilder = newInstance.newDocumentBuilder();
                        byteArrayInputStream2 = new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8));
                        try {
                            Document parse = newDocumentBuilder.parse(byteArrayInputStream2);
                            NodeList elementsByTagName = parse.getElementsByTagName("storyboard");
                            if (elementsByTagName.getLength() > 0) {
                                Node item = elementsByTagName.item(0);
                                if (item instanceof Element) {
                                    Element element = (Element) item;
                                    Element createElement = parse.createElement("trackGroup");
                                    element.appendChild(createElement);
                                    NodeList elementsByTagName2 = parse.getElementsByTagName(FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
                                    if (elementsByTagName2.getLength() > 0) {
                                        Node item2 = elementsByTagName2.item(0);
                                        element.removeChild(item2);
                                        c(parse, createElement, map, f);
                                        createElement.appendChild(item2);
                                    }
                                }
                            }
                            TransformerFactory.newInstance().newTransformer().transform(new DOMSource(parse), new StreamResult(stringWriter));
                            str2 = stringWriter.getBuffer().toString();
                        } catch (Throwable th3) {
                            th2 = th3;
                            byteArrayInputStream = byteArrayInputStream2;
                            try {
                                stringWriter.close();
                            } catch (Throwable th4) {
                                th2.addSuppressed(th4);
                            }
                            throw th2;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (IOException unused) {
            kg8.n("KeyFrameUtil", "addBlurDataToXml, close error");
        }
        try {
            stringWriter.close();
            byteArrayInputStream2.close();
        } catch (Exception e3) {
            e = e3;
            byteArrayInputStream = byteArrayInputStream2;
            kg8.n("KeyFrameUtil", "addBlurDataToXml, error : " + e.getMessage());
            if (byteArrayInputStream != null) {
                byteArrayInputStream.close();
            }
            return str2;
        } catch (Throwable th7) {
            th = th7;
            if (byteArrayInputStream2 != null) {
                try {
                    byteArrayInputStream2.close();
                } catch (IOException unused2) {
                    kg8.n("KeyFrameUtil", "addBlurDataToXml, close error");
                }
            }
            throw th;
        }
        return str2;
    }

    public static void c(Document document, Element element, Map<String, String> map, float f) {
        Element createElement = document.createElement(FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        element.appendChild(createElement);
        createElement.setAttribute("source", ":1");
        createElement.setAttribute("clipStart", String.valueOf(0));
        createElement.setAttribute("clipDuration", String.valueOf(1));
        createElement.setAttribute("repeat", String.valueOf(true));
        Element createElement2 = document.createElement("effect");
        createElement.appendChild(createElement2);
        createElement2.setAttribute("name", "fastBlur");
        Element createElement3 = document.createElement("param");
        createElement2.appendChild(createElement3);
        createElement3.setAttribute("name", StoryBoardUtils.VALUE_RADIUS);
        createElement3.setAttribute("value", String.valueOf(f));
        Element createElement4 = document.createElement("effect");
        createElement.appendChild(createElement4);
        createElement4.setAttribute("name", "transform");
        e(document, createElement4, StoryBoardUtils.VALUE_TRANS_X, String.valueOf(0));
        e(document, createElement4, StoryBoardUtils.VALUE_TRANS_Y, String.valueOf(0));
        e(document, createElement4, "scaleX", map.get("scaleX"));
        e(document, createElement4, "scaleY", map.get("scaleY"));
        e(document, createElement4, "rotationZ", map.get("rotationZ"));
    }

    public static void d(Document document, Element element, List<lq1> list, long j, long j2) {
        int i;
        int i2;
        ArraySet arraySet;
        ArraySet arraySet2;
        List<lq1> list2 = list;
        Element createElement = document.createElement(FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        element.appendChild(createElement);
        createElement.setAttribute("source", ":1");
        createElement.setAttribute("clipStart", String.valueOf(0));
        createElement.setAttribute("clipDuration", String.valueOf(j));
        Element createElement2 = document.createElement("effect");
        createElement.appendChild(createElement2);
        createElement2.setAttribute("name", "transform");
        ArraySet arraySet3 = new ArraySet();
        ArraySet arraySet4 = new ArraySet();
        ArraySet arraySet5 = new ArraySet();
        ArraySet arraySet6 = new ArraySet();
        ArraySet arraySet7 = new ArraySet();
        Collections.sort(list2, new qeb());
        int i3 = 0;
        while (i3 < list.size()) {
            int i4 = i3 + 1;
            if (i4 < list.size()) {
                lq1 lq1 = list2.get(i3);
                lq1 lq12 = list2.get(i4);
                if (lq1.e() != lq12.e()) {
                    arraySet = arraySet7;
                    i2 = i4;
                    arraySet2 = arraySet6;
                    a(document, createElement2, StoryBoardUtils.VALUE_TRANS_X, lq1.a() - j2, lq1.e(), lq12.a() - j2, lq12.e());
                } else {
                    arraySet = arraySet7;
                    i2 = i4;
                    arraySet2 = arraySet6;
                }
                if (lq1.f() != lq12.f()) {
                    a(document, createElement2, StoryBoardUtils.VALUE_TRANS_Y, lq1.a() - j2, lq1.f(), lq12.a() - j2, lq12.f());
                }
                if (lq1.c() != lq12.c()) {
                    a(document, createElement2, "scaleX", lq1.a() - j2, lq1.c(), lq12.a() - j2, lq12.c());
                }
                if (lq1.d() != lq12.d()) {
                    a(document, createElement2, "scaleY", lq1.a() - j2, lq1.d(), lq12.a() - j2, lq12.d());
                }
                if (lq1.b() != lq12.b()) {
                    a(document, createElement2, "rotationZ", lq1.a() - j2, lq1.b(), lq12.a() - j2, lq12.b());
                }
                arraySet3.add(Float.valueOf(lq1.e()));
                arraySet4.add(Float.valueOf(lq1.f()));
                arraySet5.add(Float.valueOf(lq1.c()));
                arraySet2.add(Float.valueOf(lq1.d()));
                arraySet.add(Float.valueOf(lq1.b()));
            } else {
                arraySet = arraySet7;
                i2 = i4;
                arraySet2 = arraySet6;
            }
            arraySet6 = arraySet2;
            arraySet7 = arraySet;
            i3 = i2;
            list2 = list;
        }
        Pair pair = new Pair(document, createElement2);
        Document document2 = (Document) pair.first;
        Element element2 = (Element) pair.second;
        ArrayList arrayList = new ArrayList(arraySet3);
        ArrayList arrayList2 = new ArrayList(arraySet4);
        ArrayList arrayList3 = new ArrayList(arraySet5);
        ArrayList arrayList4 = new ArrayList(arraySet6);
        ArrayList arrayList5 = new ArrayList(arraySet7);
        if (arrayList.size() == 1) {
            i = 0;
            if (((Float) arrayList.get(0)).floatValue() != 0.0f) {
                e(document2, element2, StoryBoardUtils.VALUE_TRANS_X, String.valueOf(arrayList.get(0)));
            }
        } else {
            i = 0;
        }
        if (arrayList2.size() == 1 && ((Float) arrayList2.get(i)).floatValue() != 0.0f) {
            e(document2, element2, StoryBoardUtils.VALUE_TRANS_Y, String.valueOf(arrayList2.get(i)));
        }
        if (arrayList3.size() == 1 && ((Float) arrayList3.get(i)).floatValue() != 1.0f) {
            e(document2, element2, "scaleX", String.valueOf(arrayList3.get(i)));
        }
        if (arrayList4.size() == 1 && ((Float) arrayList3.get(i)).floatValue() != 1.0f) {
            e(document2, element2, "scaleY", String.valueOf(arrayList4.get(i)));
        }
        if (arrayList5.size() == 1 && ((Float) arrayList5.get(i)).floatValue() != 0.0f) {
            e(document2, element2, "rotationZ", String.valueOf(arrayList5.get(i)));
        }
    }

    public static void e(Document document, Element element, String str, String str2) {
        Element createElement = document.createElement("param");
        element.appendChild(createElement);
        createElement.setAttribute("name", str);
        createElement.setAttribute("value", str2);
    }

    public static String f(List<lq1> list, int i, int i2, long j, long j2) {
        String str = "";
        if (list != null && list.size() > 1) {
            DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
            try {
                StringWriter stringWriter = new StringWriter();
                Document newDocument = newInstance.newDocumentBuilder().newDocument();
                newDocument.setXmlStandalone(true);
                Element createElement = newDocument.createElement("storyboard");
                newDocument.appendChild(createElement);
                createElement.setAttribute("sceneWidth", String.valueOf(i));
                createElement.setAttribute("sceneHeight", String.valueOf(i2));
                d(newDocument, createElement, list, j, j2);
                TransformerFactory.newInstance().newTransformer().transform(new DOMSource(newDocument), new StreamResult(stringWriter));
                str = stringWriter.getBuffer().toString();
                stringWriter.close();
            } catch (Exception e) {
                kg8.n("KeyFrameUtil", "setupStoryboardXml, error : " + e.getMessage());
            }
        }
        return str;
    }
}
