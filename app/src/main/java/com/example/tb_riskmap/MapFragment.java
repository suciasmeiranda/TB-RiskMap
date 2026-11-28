package com.example.tb_riskmap;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.List;

public class MapFragment extends Fragment {

    private WebView webView;

    @SuppressLint("SetJavaScriptEnabled")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_map, container, false);

        webView = view.findViewById(R.id.webview_map);
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webView.addJavascriptInterface(new WebAppInterface(), "Android");
        
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                injectMarkers();
            }
        });
        webView.loadUrl("file:///android_asset/indonesia_map.html");

        return view;
    }

    public class WebAppInterface {
        @JavascriptInterface
        public void openDetail(String provinceName) {
            if (getActivity() == null) return;
            getActivity().runOnUiThread(() -> {
                if (!isAdded()) return;
                ProvinceDetailFragment detailFragment = ProvinceDetailFragment.newInstance(provinceName);
                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, detailFragment)
                        .addToBackStack(null)
                        .commit();
            });
        }
    }

    private void injectMarkers() {
        try {
            List<ProvinceData> provinces = ProvinceRepository.getAllProvinces();
            JSONArray jsonArray = new JSONArray();
            for (ProvinceData p : provinces) {
                JSONObject obj = new JSONObject();
                obj.put("name", p.getName());
                obj.put("lat", p.getLat());
                obj.put("lng", p.getLng());
                obj.put("riskLevel", p.getRiskClass());
                obj.put("score", p.getRiskScore());
                jsonArray.put(obj);
            }
            String script = "initMarkers(" + jsonArray.toString() + ")";
            webView.evaluateJavascript(script, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
