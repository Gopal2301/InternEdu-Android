package com.example.internedu.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.internedu.R;
import com.example.internedu.adapter.ApplicationAdapter;
import com.example.internedu.database.DatabaseHelper;
import com.example.internedu.models.Application;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


public class ManageApplicationsActivity extends AppCompatActivity {


    RecyclerView recyclerApplications;
    SearchView searchApplications;

    Button btnExportCSV;
    Button btnExportPDF;


    DatabaseHelper databaseHelper;

    ArrayList<Application> applicationList;

    ApplicationAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_applications);


        recyclerApplications = findViewById(R.id.recyclerApplications);

        searchApplications = findViewById(R.id.searchApplications);

        btnExportCSV = findViewById(R.id.btnExportCSV);

        btnExportPDF = findViewById(R.id.btnExportPDF);



        recyclerApplications.setLayoutManager(
                new LinearLayoutManager(this)
        );


        databaseHelper = new DatabaseHelper(this);


        applicationList = databaseHelper.getAllApplications();



        adapter = new ApplicationAdapter(
                this,
                applicationList
        );


        recyclerApplications.setAdapter(adapter);



        // Search Applications

        searchApplications.setOnQueryTextListener(
                new SearchView.OnQueryTextListener() {


                    @Override
                    public boolean onQueryTextSubmit(String query) {

                        return false;

                    }


                    @Override
                    public boolean onQueryTextChange(String newText) {

                        filter(newText);

                        return true;

                    }

                }
        );




        // Export CSV Button

        btnExportCSV.setOnClickListener(v -> {

            exportCSV();

        });



        // Export PDF Button

        btnExportPDF.setOnClickListener(v -> {

            exportPDF();

        });


    }




    // Filter Applications

    private void filter(String text) {


        ArrayList<Application> filteredList = new ArrayList<>();


        for(Application application : applicationList){


            if(application.getJobTitle()
                    .toLowerCase()
                    .contains(text.toLowerCase())

                    ||

                    application.getCompany()
                            .toLowerCase()
                            .contains(text.toLowerCase())

                    ||

                    application.getApplicantName()
                            .toLowerCase()
                            .contains(text.toLowerCase())){


                filteredList.add(application);

            }

        }


        adapter.filterList(filteredList);

    }





    // Export CSV

    private void exportCSV(){


        try {


            File file = new File(
                    getExternalFilesDir(null),
                    "Applications_Report.csv"
            );



            FileWriter writer = new FileWriter(file);



            writer.append(
                    "Job Title,Company,Location,Applicant,Email,Mobile,Status\n"
            );



            for(Application application : applicationList){


                writer.append(application.getJobTitle()).append(",");

                writer.append(application.getCompany()).append(",");

                writer.append(application.getLocation()).append(",");

                writer.append(application.getApplicantName()).append(",");

                writer.append(application.getApplicantEmail()).append(",");

                writer.append(application.getApplicantMobile()).append(",");

                writer.append(application.getStatus()).append("\n");


            }



            writer.flush();

            writer.close();



            Toast.makeText(
                    this,
                    "CSV Saved:\n" + file.getAbsolutePath(),
                    Toast.LENGTH_LONG
            ).show();



        }
        catch(IOException e){


            e.printStackTrace();


            Toast.makeText(
                    this,
                    "CSV Export Failed",
                    Toast.LENGTH_SHORT
            ).show();


        }


    }







    // Export PDF

    private void exportPDF(){


        try {


            File file = new File(
                    getExternalFilesDir(null),
                    "Applications_Report.pdf"
            );



            PdfWriter writer =
                    new PdfWriter(
                            new FileOutputStream(file)
                    );



            PdfDocument pdfDocument =
                    new PdfDocument(writer);



            Document document =
                    new Document(pdfDocument);



            document.add(
                    new Paragraph(
                            "InternEdu Applications Report"
                    )
            );



            document.add(
                    new Paragraph(
                            "--------------------------------------"
                    )
            );




            for(Application application : applicationList){



                document.add(
                        new Paragraph(
                                "Job : "
                                        + application.getJobTitle()
                        )
                );


                document.add(
                        new Paragraph(
                                "Company : "
                                        + application.getCompany()
                        )
                );


                document.add(
                        new Paragraph(
                                "Location : "
                                        + application.getLocation()
                        )
                );


                document.add(
                        new Paragraph(
                                "Applicant : "
                                        + application.getApplicantName()
                        )
                );


                document.add(
                        new Paragraph(
                                "Email : "
                                        + application.getApplicantEmail()
                        )
                );


                document.add(
                        new Paragraph(
                                "Mobile : "
                                        + application.getApplicantMobile()
                        )
                );


                document.add(
                        new Paragraph(
                                "Status : "
                                        + application.getStatus()
                        )
                );



                document.add(
                        new Paragraph(
                                "-----------------------------"
                        )
                );


            }



            document.close();



            Toast.makeText(
                    this,
                    "PDF Saved:\n" + file.getAbsolutePath(),
                    Toast.LENGTH_LONG
            ).show();



        }
        catch(Exception e){


            e.printStackTrace();



            Toast.makeText(
                    this,
                    "PDF Export Failed",
                    Toast.LENGTH_SHORT
            ).show();


        }


    }


}