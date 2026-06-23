package com.example.tp4;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.net.URL;
import java.util.List;

public class MeteoListModel extends ArrayAdapter<MeteoItem> {

    private final Context context;
    private final List<MeteoItem> items;

    public MeteoListModel(Context context, List<MeteoItem> items) {
        super(context, 0, items);
        this.context = context;
        this.items   = items;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null)
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_meteo, parent, false);

        MeteoItem item = items.get(position);

        TextView tvDate     = convertView.findViewById(R.id.tv_date);
        TextView tvTempMin  = convertView.findViewById(R.id.tv_temp_min);
        TextView tvTempMax  = convertView.findViewById(R.id.tv_temp_max);
        TextView tvPression = convertView.findViewById(R.id.tv_pression);
        TextView tvHumidite = convertView.findViewById(R.id.tv_humidite);
        ImageView ivIcone   = convertView.findViewById(R.id.iv_icone);

        tvDate.setText(item.getDate());
        tvTempMin.setText("Min : " + item.getTempMin() + " °C");
        tvTempMax.setText("Max : " + item.getTempMax() + " °C");
        tvPression.setText("Pression : " + item.getPression() + " hPa");
        tvHumidite.setText("Humidité : " + item.getHumidite() + " %");

        // Charger l'icône depuis l'URL dans un thread séparé
        ivIcone.setImageResource(android.R.drawable.ic_menu_gallery);
        final String url = item.getIconUrl();
        final ImageView iv = ivIcone;

        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Bitmap bmp = BitmapFactory.decodeStream(new URL(url).openStream());
                    if (bmp != null) {
                        ((Activity) context).runOnUiThread(new Runnable() {
                            @Override public void run() { iv.setImageBitmap(bmp); }
                        });
                    }
                } catch (Exception e) { e.printStackTrace(); }
            }
        }).start();

        return convertView;
    }
}
