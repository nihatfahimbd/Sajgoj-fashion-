package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.QuestionAnswer
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Product
import com.example.data.model.ProductQuestion

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AdminQaManagementHub(
  questions: List<ProductQuestion>,
  products: List<Product>,
  onReplyQuestion: (questionId: String, answer: String) -> Unit,
  onToggleVisibility: (questionId: String) -> Unit,
  onDeleteQuestion: (questionId: String) -> Unit,
  modifier: Modifier = Modifier
) {
  var filterKey by remember { mutableStateOf("ALL") } // ALL, PENDING, ANSWERED
  var searchQuery by remember { mutableStateOf("") }
  val draftReplies = remember { mutableStateMapOf<String, String>() }

  val pendingCount = remember(questions) { questions.count { it.answer.isBlank() } }
  val answeredCount = remember(questions) { questions.count { it.answer.isNotBlank() } }

  val filteredQuestions = remember(questions, filterKey, searchQuery) {
    val q = searchQuery.trim().lowercase()
    questions.filter { item ->
      val isAnswered = item.answer.isNotBlank()
      val matchesTab = when (filterKey) {
        "PENDING" -> !isAnswered
        "ANSWERED" -> isAnswered
        else -> true
      }
      val matchesSearch = q.isBlank() ||
        item.productName.lowercase().contains(q) ||
        item.customerName.lowercase().contains(q) ||
        item.customerPhone.lowercase().contains(q) ||
        item.question.lowercase().contains(q) ||
        item.answer.lowercase().contains(q)
      matchesTab && matchesSearch
    }
  }

  val quickTemplates = remember {
    listOf(
      "জি আপু, এটি ১০০% অরিজিনাল ও প্রিমিয়াম কোয়ালিটির পণ্য। নিশ্চিন্তে অর্ডার করতে পারেন।",
      "ঢাকায় ২৪-৪৮ ঘণ্টা এবং সারা বাংলাদেশে ২-৪ কার্যদিবসের মধ্যে হোম ডেলিভারি হয়।",
      "জি, প্রতিটি সাইজ ও কালার স্টকে রয়েছে। প্রোডাক্টের সাইজ চার্ট বা বিবরণ অনুযায়ী বেছে নিতে পারেন।",
      "ক্যাশ অন ডেলিভারি সুবিধা রয়েছে — পণ্য হাতে পেয়ে দেখে মূল্য পরিশোধ করতে পারবেন।"
    )
  }

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .testTag("admin_qa_management_hub"),
    contentPadding = PaddingValues(bottom = 24.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    item {
      Surface(
        shape = RoundedCornerShape(20.dp),
        color = AdminHubCreamBg,
        border = BorderStroke(1.8.dp, AdminHubRedBorder),
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Box(
              modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(AdminHubPrimaryRed),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.QuestionAnswer,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(22.dp)
              )
            }
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "প্রোডাক্ট Q&A (কাস্টমার প্রশ্ন ও উত্তর)",
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                color = AdminHubBlackText
              )
              Text(
                text = "প্রোডাক্ট ডিটেইলস থেকে আসা প্রশ্নের উত্তর দিন — রিপ্লাই দিলেই পেজে লাইভ দেখাবে",
                fontSize = 11.5.sp,
                color = AdminHubBlackText.copy(alpha = 0.78f)
              )
            }
          }

          Row(
            modifier = Modifier
              .fillMaxWidth()
              .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            QaStatPill("মোট প্রশ্ন", "${questions.size}", AdminHubBlackText, Color.White)
            QaStatPill("⏳ উত্তর বাকি", "$pendingCount", Color(0xFF991B1B), Color(0xFFFEE2E2))
            QaStatPill("✅ উত্তর দেওয়া", "$answeredCount", Color(0xFF166534), Color(0xFFDCFCE7))
          }

          FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            listOf(
              "ALL" to "সব (${questions.size})",
              "PENDING" to "⏳ উত্তর বাকি ($pendingCount)",
              "ANSWERED" to "✅ উত্তর দেওয়া ($answeredCount)"
            ).forEach { (key, label) ->
              val selected = filterKey == key
              Surface(
                shape = RoundedCornerShape(50),
                color = if (selected) AdminHubPrimaryRed else Color.White,
                border = BorderStroke(1.2.dp, AdminHubRedBorder),
                modifier = Modifier
                  .heightIn(min = 48.dp)
                  .clip(RoundedCornerShape(50))
                  .clickable { filterKey = key }
                  .testTag("qa_filter_$key")
              ) {
                Box(
                  contentAlignment = Alignment.Center,
                  modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                ) {
                  Text(
                    text = label,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (selected) Color.White else AdminHubBlackText
                  )
                }
              }
            }
          }

          OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("পণ্য, কাস্টমার বা প্রশ্ন লিখে খুঁজুন...", fontSize = 12.sp) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = AdminHubPrimaryRed) },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
              focusedBorderColor = AdminHubPrimaryRed,
              unfocusedBorderColor = AdminHubRedBorder.copy(alpha = 0.6f),
              focusedContainerColor = Color.White,
              unfocusedContainerColor = Color.White
            ),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("qa_search_input")
          )
        }
      }
    }

    if (filteredQuestions.isEmpty()) {
      item {
        Surface(
          shape = RoundedCornerShape(20.dp),
          color = AdminHubCreamBg,
          border = BorderStroke(1.5.dp, AdminHubRedBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Text(text = "💬", fontSize = 32.sp)
            Text(
              text = if (questions.isEmpty()) "এখনও কোনো প্রশ্ন আসেনি" else "এই ফিল্টারে কোনো প্রশ্ন পাওয়া যায়নি",
              fontSize = 14.sp,
              fontWeight = FontWeight.Black,
              color = AdminHubBlackText
            )
            Text(
              text = "কাস্টমাররা প্রোডাক্ট ডিটেইলস পেজে 'প্রশ্ন জিজ্ঞাসা করুন' থেকে প্রশ্ন করলে এখানে দেখা যাবে।",
              fontSize = 11.5.sp,
              color = AdminHubBlackText.copy(alpha = 0.72f)
            )
          }
        }
      }
    } else {
      items(filteredQuestions, key = { it.id }) { qa ->
        val prod = remember(products, qa.productId) { products.find { it.id == qa.productId } }
        val isAnswered = qa.answer.isNotBlank()
        val draftText = draftReplies[qa.id] ?: qa.answer

        Surface(
          shape = RoundedCornerShape(20.dp),
          color = AdminHubCreamBg,
          border = BorderStroke(1.6.dp, AdminHubRedBorder),
          shadowElevation = 2.dp,
          modifier = Modifier
            .fillMaxWidth()
            .testTag("admin_qa_card_${qa.id}")
        ) {
          Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
          ) {
            // Product Header
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color.White,
                border = BorderStroke(1.dp, AdminHubRedBorder.copy(alpha = 0.4f)),
                modifier = Modifier.size(44.dp)
              ) {
                AppImage(
                  model = prod?.imageUrl?.takeIf { it.isNotBlank() } ?: qa.productImage,
                  contentDescription = prod?.name ?: qa.productName,
                  modifier = Modifier.fillMaxSize()
                )
              }
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = prod?.name ?: qa.productName.ifBlank { "অজানা পণ্য" },
                  fontSize = 13.sp,
                  fontWeight = FontWeight.Black,
                  color = AdminHubBlackText,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                Text(
                  text = if (prod != null) "৳${prod.price} • SKU: ${prod.sku}" else "Product ID: ${qa.productId}",
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF991B1B)
                )
              }
              Surface(
                shape = RoundedCornerShape(50),
                color = if (isAnswered) Color(0xFFDCFCE7) else Color(0xFFFEF3C7),
                border = BorderStroke(1.dp, if (isAnswered) Color(0xFF16A34A) else Color(0xFFF59E0B))
              ) {
                Text(
                  text = if (isAnswered) "✅ উত্তর দেওয়া" else "⏳ উত্তর বাকি",
                  fontSize = 10.sp,
                  fontWeight = FontWeight.Black,
                  color = if (isAnswered) Color(0xFF166534) else Color(0xFF92400E),
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
              }
            }

            HorizontalDivider(color = AdminHubRedBorder.copy(alpha = 0.25f))

            // Customer Question Card
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = Color.White,
              border = BorderStroke(1.dp, AdminHubRedBorder.copy(alpha = 0.45f)),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(
                modifier = Modifier.padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween
                ) {
                  Text(
                    text = "👤 ${qa.customerName.ifBlank { "গ্রাহক" }}" + if (qa.customerPhone.isNotBlank()) " (${qa.customerPhone})" else "",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = AdminHubBlackText
                  )
                  Text(
                    text = qa.askedAt.ifBlank { "সাম্প্রতিক" },
                    fontSize = 10.sp,
                    color = Color(0xFF64748B)
                  )
                }
                Row(
                  verticalAlignment = Alignment.Top,
                  horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                  Box(
                    modifier = Modifier
                      .size(22.dp)
                      .clip(CircleShape)
                      .background(AdminHubPrimaryRed),
                    contentAlignment = Alignment.Center
                  ) {
                    Text("প্র", fontSize = 10.sp, fontWeight = FontWeight.Black, color = Color.White)
                  }
                  Text(
                    text = qa.question,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = AdminHubBlackText,
                    modifier = Modifier.weight(1f)
                  )
                }
              }
            }

            // Existing Reply Preview
            if (isAnswered) {
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFFF0FDF4),
                border = BorderStroke(1.dp, Color(0xFF16A34A).copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
              ) {
                Column(
                  modifier = Modifier.padding(10.dp),
                  verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                  ) {
                    Text(
                      text = "✓ ${qa.answeredBy.ifBlank { "সাজগোজ এডমিন" }}",
                      fontSize = 10.5.sp,
                      fontWeight = FontWeight.Black,
                      color = Color(0xFF166534)
                    )
                    if (qa.answeredAt.isNotBlank()) {
                      Text(text = qa.answeredAt, fontSize = 10.sp, color = Color(0xFF15803D))
                    }
                  }
                  Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                  ) {
                    Box(
                      modifier = Modifier
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF16A34A)),
                      contentAlignment = Alignment.Center
                    ) {
                      Text("উ", fontSize = 10.sp, fontWeight = FontWeight.Black, color = Color.White)
                    }
                    Text(
                      text = qa.answer,
                      fontSize = 12.5.sp,
                      fontWeight = FontWeight.Medium,
                      color = AdminHubBlackText,
                      modifier = Modifier.weight(1f)
                    )
                  }
                }
              }
            }

            // Quick Reply Templates
            Text(
              text = "⚡ দ্রুত রিপ্লাই টেমপ্লেট:",
              fontSize = 10.5.sp,
              fontWeight = FontWeight.Black,
              color = AdminHubBlackText.copy(alpha = 0.78f)
            )
            FlowRow(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(6.dp),
              verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              quickTemplates.forEach { tpl ->
                Surface(
                  shape = RoundedCornerShape(50),
                  color = Color.White,
                  border = BorderStroke(1.dp, AdminHubRedBorder.copy(alpha = 0.5f)),
                  modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable { draftReplies[qa.id] = tpl }
                ) {
                  Text(
                    text = "+ ${tpl.take(28)}...",
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = AdminHubBlackText,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                  )
                }
              }
            }

            // Reply Input Field
            OutlinedTextField(
              value = draftText,
              onValueChange = { draftReplies[qa.id] = it },
              label = { Text("সাজগোজ এডমিনের উত্তর লিখুন", fontSize = 12.sp) },
              minLines = 2,
              maxLines = 4,
              shape = RoundedCornerShape(14.dp),
              colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AdminHubPrimaryRed,
                unfocusedBorderColor = AdminHubRedBorder.copy(alpha = 0.6f),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
              ),
              modifier = Modifier
                .fillMaxWidth()
                .testTag("qa_reply_input_${qa.id}")
            )

            // Action Buttons (>= 48.dp touch target)
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              OutlinedButton(
                onClick = { onToggleVisibility(qa.id) },
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.2.dp, AdminHubRedBorder),
                modifier = Modifier.heightIn(min = 48.dp)
              ) {
                Icon(
                  imageVector = if (qa.isVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                  contentDescription = if (qa.isVisible) "হাইড করুন" else "শো করুন",
                  tint = AdminHubBlackText,
                  modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = if (qa.isVisible) "হাইড" else "শো",
                  fontSize = 11.5.sp,
                  fontWeight = FontWeight.Bold,
                  color = AdminHubBlackText
                )
              }

              OutlinedButton(
                onClick = { onDeleteQuestion(qa.id) },
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.2.dp, AdminHubRedBorder),
                modifier = Modifier.heightIn(min = 48.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.DeleteOutline,
                  contentDescription = "মুছুন",
                  tint = Color(0xFF991B1B),
                  modifier = Modifier.size(16.dp)
                )
              }

              Button(
                onClick = {
                  onReplyQuestion(qa.id, draftText)
                  draftReplies.remove(qa.id)
                },
                colors = ButtonDefaults.buttonColors(
                  containerColor = AdminHubPrimaryRed,
                  contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                  .weight(1f)
                  .heightIn(min = 48.dp)
                  .testTag("qa_reply_submit_${qa.id}")
              ) {
                Icon(
                  imageVector = if (isAnswered) Icons.Default.CheckCircle else Icons.Default.Send,
                  contentDescription = null,
                  modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = if (isAnswered) "আপডেট" else "উত্তর প্রকাশ করুন",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Black,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun QaStatPill(
  label: String,
  value: String,
  textColor: Color,
  bgColor: Color
) {
  Surface(
    shape = RoundedCornerShape(50),
    color = bgColor,
    border = BorderStroke(1.dp, AdminHubRedBorder.copy(alpha = 0.5f))
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
      horizontalArrangement = Arrangement.spacedBy(5.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = label, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = textColor)
      Text(text = value, fontSize = 12.sp, fontWeight = FontWeight.Black, color = textColor)
    }
  }
}
