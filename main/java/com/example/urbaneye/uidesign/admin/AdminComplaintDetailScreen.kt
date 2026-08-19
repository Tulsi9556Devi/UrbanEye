package com.example.urbaneye.ui.admin

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.urbaneye.viewmodel.AdminComplaintDetailViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminComplaintDetailScreen(

    complaintId: String,

    onBack: () -> Unit

) {

    val context = LocalContext.current

    val viewModel: AdminComplaintDetailViewModel = viewModel()


    LaunchedEffect(complaintId) {

        viewModel.loadComplaint(
            complaintId
        )

    }


    val complaint = viewModel.complaint


    if (complaint == null) {

        Box(

            modifier = Modifier.fillMaxSize(),

            contentAlignment = Alignment.Center

        ) {

            CircularProgressIndicator()

        }

        return

    }


    var department by remember {

        mutableStateOf(
            complaint.department
        )

    }


    var engineer by remember {

        mutableStateOf(
            complaint.assignedAdmin
        )

    }


    var status by remember {

        mutableStateOf(
            complaint.status
        )

    }



    LaunchedEffect(viewModel.success) {

        if(viewModel.success){

            Toast.makeText(
                context,
                "Complaint Updated",
                Toast.LENGTH_SHORT
            ).show()


            viewModel.clearState()

            onBack()

        }

    }



    LaunchedEffect(viewModel.errorMessage) {

        viewModel.errorMessage?.let {

            Toast.makeText(
                context,
                it,
                Toast.LENGTH_LONG
            ).show()

        }

    }



    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        "Complaint Details"
                    )

                },


                navigationIcon = {

                    IconButton(

                        onClick = onBack

                    ){

                        Icon(

                            Icons.Default.ArrowBack,

                            contentDescription = null

                        )

                    }

                }

            )

        }

    ){ padding ->



        Column(

            modifier = Modifier

                .fillMaxSize()

                .padding(padding)

                .verticalScroll(
                    rememberScrollState()
                )

                .padding(20.dp)

        ){


            AsyncImage(

                model = complaint.imageUrl,

                contentDescription = null,

                modifier = Modifier

                    .fillMaxWidth()

                    .height(220.dp)

                    .clip(
                        RoundedCornerShape(20.dp)
                    ),

                contentScale = ContentScale.Crop

            )



            Spacer(
                Modifier.height(20.dp)
            )



            Text(

                text = complaint.title,

                style = MaterialTheme.typography.headlineSmall,

                fontWeight = FontWeight.Bold

            )



            Spacer(
                Modifier.height(8.dp)
            )



            Text(

                text = complaint.description,

                style = MaterialTheme.typography.bodyLarge

            )



            Spacer(
                Modifier.height(24.dp)
            )


            HorizontalDivider()


            Spacer(
                Modifier.height(18.dp)
            )


            Text(

                text = "Citizen Information",

                style = MaterialTheme.typography.titleLarge,

                fontWeight = FontWeight.Bold

            )


            Spacer(
                Modifier.height(12.dp)
            )


            DetailRow(
                "Citizen",
                complaint.userName
            )


            DetailRow(
                "Category",
                complaint.category
            )


            DetailRow(
                "Complaint ID",
                complaint.complaintId
            )


            DetailRow(
                "Address",
                complaint.address
            )
            Spacer(
                Modifier.height(24.dp)
            )


            FilledTonalButton(

                onClick = {


                    val uri = Uri.parse(

                        "geo:${complaint.latitude},${complaint.longitude}?q=${complaint.latitude},${complaint.longitude}"

                    )


                    context.startActivity(

                        Intent(

                            Intent.ACTION_VIEW,

                            uri

                        )

                    )


                },

                modifier = Modifier.fillMaxWidth()

            ) {


                Icon(

                    Icons.Default.LocationOn,

                    contentDescription = null

                )


                Spacer(

                    Modifier.width(8.dp)

                )


                Text(

                    "Open Location"

                )

            }



            Spacer(

                Modifier.height(28.dp)

            )



            Text(

                text = "Department",

                style = MaterialTheme.typography.titleMedium,

                fontWeight = FontWeight.Bold

            )


            Spacer(

                Modifier.height(10.dp)

            )



            var departmentExpanded by remember {

                mutableStateOf(false)

            }



            ExposedDropdownMenuBox(

                expanded = departmentExpanded,

                onExpandedChange = {

                    departmentExpanded = !departmentExpanded

                }

            ) {



                OutlinedTextField(

                    value = department,

                    onValueChange = {},

                    readOnly = true,

                    modifier = Modifier

                        .fillMaxWidth()

                        .menuAnchor(),


                    label = {

                        Text(
                            "Select Department"
                        )

                    },


                    trailingIcon = {

                        ExposedDropdownMenuDefaults.TrailingIcon(

                            expanded = departmentExpanded

                        )

                    }

                )




                ExposedDropdownMenu(

                    expanded = departmentExpanded,

                    onDismissRequest = {

                        departmentExpanded = false

                    }

                ) {



                    listOf(

                        "Road",

                        "Water",

                        "Electricity",

                        "Garbage",

                        "Drainage"

                    ).forEach { item ->



                        DropdownMenuItem(

                            text = {

                                Text(item)

                            },


                            onClick = {


                                department = item

                                departmentExpanded = false


                            }

                        )

                    }

                }

            }




            Spacer(

                Modifier.height(24.dp)

            )




            Text(

                text = "Assign Engineer",

                style = MaterialTheme.typography.titleMedium,

                fontWeight = FontWeight.Bold

            )



            Spacer(

                Modifier.height(10.dp)

            )




            var engineerExpanded by remember {

                mutableStateOf(false)

            }





            ExposedDropdownMenuBox(

                expanded = engineerExpanded,

                onExpandedChange = {

                    engineerExpanded = !engineerExpanded

                }

            ) {



                OutlinedTextField(

                    value = engineer,

                    onValueChange = {},

                    readOnly = true,


                    modifier = Modifier

                        .fillMaxWidth()

                        .menuAnchor(),



                    label = {

                        Text(
                            "Assign Engineer"
                        )

                    },



                    trailingIcon = {

                        ExposedDropdownMenuDefaults.TrailingIcon(

                            expanded = engineerExpanded

                        )

                    }

                )





                ExposedDropdownMenu(

                    expanded = engineerExpanded,

                    onDismissRequest = {

                        engineerExpanded = false

                    }

                ) {



                    listOf(

                        "Officer 1",

                        "Officer 2",

                        "Officer 3"

                    ).forEach { item ->




                        DropdownMenuItem(

                            text = {

                                Text(item)

                            },


                            onClick = {


                                engineer = item

                                engineerExpanded = false


                            }

                        )

                    }

                }

            }





            Spacer(

                Modifier.height(24.dp)

            )





            Text(

                text = "Complaint Status",

                style = MaterialTheme.typography.titleMedium,

                fontWeight = FontWeight.Bold

            )




            Spacer(

                Modifier.height(10.dp)

            )





            SingleChoiceSegmentedButtonRow {



                listOf(

                    "Pending",

                    "Assigned",

                    "In Progress",

                    "Resolved"

                ).forEachIndexed { index, item ->




                    SegmentedButton(

                        shape = SegmentedButtonDefaults.itemShape(

                            index = index,

                            count = 4

                        ),


                        selected = status == item,


                        onClick = {

                            status = item

                        }

                    ) {



                        Text(item)

                    }

                }

            }
            Spacer(

                Modifier.height(28.dp)

            )



            Text(

                text = "Completion Image",

                style = MaterialTheme.typography.titleMedium,

                fontWeight = FontWeight.Bold

            )



            Spacer(

                Modifier.height(12.dp)

            )



            if (complaint.completionImageUrl.isNotBlank()) {


                AsyncImage(

                    model = complaint.completionImageUrl,

                    contentDescription = null,


                    modifier = Modifier

                        .fillMaxWidth()

                        .height(220.dp)

                        .clip(

                            RoundedCornerShape(18.dp)

                        ),


                    contentScale = ContentScale.Crop

                )


            } else {



                Card(

                    modifier = Modifier

                        .fillMaxWidth()

                        .height(180.dp),


                    colors = CardDefaults.cardColors(

                        containerColor = MaterialTheme.colorScheme.surfaceVariant

                    )

                ) {



                    Box(

                        modifier = Modifier.fillMaxSize(),

                        contentAlignment = Alignment.Center

                    ) {



                        Text(

                            "Completion Image Not Uploaded"

                        )

                    }

                }

            }




            Spacer(

                Modifier.height(32.dp)

            )




            Button(

                modifier = Modifier.fillMaxWidth(),


                enabled = !viewModel.isLoading,


                onClick = {



                    viewModel.updateDepartment(

                        department

                    )



                    viewModel.updateAssignedAdmin(

                        engineer

                    )



                    viewModel.updateStatus(

                        status

                    )



                    viewModel.saveChanges()


                }

            ) {



                Icon(

                    Icons.Default.Save,

                    contentDescription = null

                )



                Spacer(

                    Modifier.width(8.dp)

                )



                Text(

                    if(viewModel.isLoading)

                        "Saving..."

                    else

                        "Save Changes"

                )

            }





            Spacer(

                Modifier.height(14.dp)

            )





            OutlinedButton(

                modifier = Modifier.fillMaxWidth(),



                colors = ButtonDefaults.outlinedButtonColors(

                    contentColor = MaterialTheme.colorScheme.error

                ),



                onClick = {



                    viewModel.deleteComplaint()


                }

            ) {



                Icon(

                    Icons.Default.Delete,

                    contentDescription = null

                )



                Spacer(

                    Modifier.width(8.dp)

                )



                Text(

                    "Delete Complaint"

                )

            }





            Spacer(

                Modifier.height(30.dp)

            )



        }

    }

}





// MOVED OUTSIDE THE SCREEN FUNCTION
// This fixes:
// "Modifier 'private' is not applicable to local function"

@Composable
fun DetailRow(

    title: String,

    value: String

) {



    Column(

        modifier = Modifier.padding(

            vertical = 6.dp

        )

    ) {



        Text(

            text = title,

            style = MaterialTheme.typography.labelMedium,

            color = MaterialTheme.colorScheme.primary

        )
        Text(

            text = value,

            style = MaterialTheme.typography.bodyLarge

        )

    }

}