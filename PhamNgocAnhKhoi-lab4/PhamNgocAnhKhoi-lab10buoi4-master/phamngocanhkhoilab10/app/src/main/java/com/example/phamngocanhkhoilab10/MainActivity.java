package com.example.phamngocanhkhoilab10;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<JokeAdapter.Joke> jokes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        jokes = getSampleJokes();

        RecyclerView recyclerView = findViewById(R.id.recyclerJokes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        JokeAdapter adapter = new JokeAdapter(jokes, this::openJokeDetail);
        recyclerView.setAdapter(adapter);
    }

    private List<JokeAdapter.Joke> getSampleJokes() {
        List<JokeAdapter.Joke> jokes = new ArrayList<>();
        jokes.add(new JokeAdapter.Joke(
                "Nỗi sợ của bệnh nhân",
                "Bệnh nhân sợ kim tiêm nên xin uống thuốc...",
                "Truyện cười: “Nỗi sợ của bệnh nhân”\n\n"
                        + "Một ông bệnh nhân rất sợ tiêm, vừa bước vào phòng khám đã run bần bật.\n\n"
                        + "Bác sĩ hỏi:\n\n"
                        + "– “Ông bị gì?”\n\n"
                        + "Ông đáp trong tuyệt vọng:\n\n"
                        + "– “Dạ… em đau họng ạ.”\n\n"
                        + "Bác sĩ xem sơ rồi nói:\n\n"
                        + "– “Không sao, tôi chỉ cần tiêm cho ông một mũi là khỏi.”\n\n"
                        + "Nghe tới “tiêm”, mặt ông tái mét.\n\n"
                        + "Ông lập tức hỏi:\n\n"
                        + "– “Dạ… bác sĩ cho em uống thuốc được không ạ?”\n\n"
                        + "Bác sĩ đáp:\n\n"
                        + "– “Không được, trường hợp này phải tiêm.”\n\n"
                        + "Ông bệnh nhân càng hoảng loạn, cố viện cớ:\n\n"
                        + "– “Nhưng mà… em sợ kim tiêm lắm. Bác sĩ có cách nào khác không?”\n\n"
                        + "Bác sĩ suy nghĩ một lát rồi bảo:\n\n"
                        + "– “Có. Nếu ông không muốn tiêm thì tôi sẽ kê thuốc uống.”\n\n"
                        + "Ông bệnh nhân thở phào nhẹ nhõm:\n\n"
                        + "– “Trời ơi may quá! Thuốc gì vậy bác sĩ?”\n\n"
                        + "Bác sĩ nhìn thẳng và nói:\n\n"
                        + "– “Thuốc… hết sợ tiêm. Uống xong là tôi tiêm tiếp!”\n\n"
                        + "Ông bệnh nhân:\n\n"
                        + "– “Thôi… bác tiêm luôn đi.”",
                R.drawable.joke_icon_1
        ));
        jokes.add(new JokeAdapter.Joke(
                "Đoán bệnh bằng… câu hỏi",
                "Bác sĩ kiểm tra bằng cách hỏi các câu hỏi...",
                "Truyện cười: “Đoán bệnh bằng… câu hỏi”\n\n"
                        + "Một anh chàng đến gặp bác sĩ, mặt mũi buồn rầu:\n\n"
                        + "– “Thưa bác sĩ, dạo này tôi hay cảm thấy mình ngu ngu thế nào ấy…”\n\n"
                        + "Bác sĩ nói:\n\n"
                        + "– “Vậy để tôi hỏi vài câu để kiểm tra nhé.”\n\n"
                        + "Anh gật đầu.\n\n"
                        + "Bác sĩ hỏi:\n\n"
                        + "– “Nếu tôi lấy một con mắt của anh ra, anh còn nhìn thấy không?”\n\n"
                        + "Anh đáp ngay:\n\n"
                        + "– “Dạ còn ạ, một mắt vẫn nhìn được.”\n\n"
                        + "Bác sĩ gật gù:\n\n"
                        + "– “Nếu tôi lấy luôn tai trái của anh?”\n\n"
                        + "– “Dạ vẫn nghe bằng tai phải được.”\n\n"
                        + "Bác sĩ tiếp tục:\n\n"
                        + "– “Nếu tôi lấy luôn tay phải?”\n\n"
                        + "– “Dạ còn tay trái.”\n\n"
                        + "Cuối cùng bác sĩ hỏi:\n\n"
                        + "– “Thế nếu tôi lấy luôn… cái đầu của anh?”\n\n"
                        + "Anh chàng suy nghĩ rất lâu, rồi trả lời rất tự tin:\n\n"
                        + "– “À thế thì… chắc tôi vẫn đau họng với đau đầu như thường.”\n\n"
                        + "Bác sĩ trợn mắt:\n\n"
                        + "– “Không có đầu mà còn đau đầu?”\n\n"
                        + "Anh chàng thở dài:\n\n"
                        + "– “Thì bác sĩ bảo tôi ngu mà!”",
                R.drawable.joke_icon_2
        ));
        jokes.add(new JokeAdapter.Joke(
                "Bác sĩ và cái nhiệt kế",
                "Bác sĩ quên bút và phát hiện có nhiệt kế trong túi...",
                "Truyện cười: “Bác sĩ và cái nhiệt kế”\n\n"
                        + "Một ông bệnh nhân đến khám, vẻ mặt lo lắng:\n\n"
                        + "– “Bác sĩ ơi, dạo gần đây tôi hay quên lắm. Nhớ nhớ quên quên, nhiều lúc còn quên cả mình đang làm gì.”\n\n"
                        + "Bác sĩ gật gù rồi cầm bút chuẩn bị ghi chép. Nhưng khi mở túi áo, ông phát hiện…\n\n"
                        + "trong túi không có bút, mà là cái nhiệt kế.\n\n"
                        + "Bác sĩ nhìn nó vài giây, rồi thở dài:\n\n"
                        + "– “Trời ơi… lại có đứa nào lấy mất cây bút của tôi rồi nhét cái nhiệt kế vào đây!”\n\n"
                        + "Ông bệnh nhân nghe xong liền nói:\n\n"
                        + "– “Bác sĩ cũng hay quên vậy là nặng hơn tôi rồi đó.”\n\n"
                        + "Bác sĩ bình thản đáp:\n\n"
                        + "– “Không, không… tôi chỉ lo một chuyện khác thôi.”\n\n"
                        + "– “Chuyện gì ạ?”\n\n"
                        + "Bác sĩ nhăn mặt:\n\n"
                        + "– “Không biết bây giờ cái bút của tôi… đang ở đâu nếu cái nhiệt kế đang ở trong túi áo.”\n\n"
                        + "Ông bệnh nhân trợn mắt:\n\n"
                        + "– “… Vậy từ nãy giờ bác sĩ ký toa bằng cái gì?”",
                R.drawable.joke_icon_3
        ));
        jokes.add(new JokeAdapter.Joke(
                "Khám mắt siêu cấp",
                "Ông lão khám mắt và phát hiện bảng đo thị lực bị để ngược...",
                "Truyện cười: “Khám mắt siêu cấp”\n\n"
                        + "Một ông lão đến bệnh viện khám mắt. Ông nhìn bảng đo thị lực từ xa, rồi lắc đầu:\n\n"
                        + "– “Bác sĩ ơi, tôi không thấy gì hết… Mờ lắm!”\n\n"
                        + "Bác sĩ nhẹ nhàng hỏi:\n\n"
                        + "– “Ông đứng cách xa quá à?”\n\n"
                        + "Ông lão đáp:\n\n"
                        + "– “Dạ đâu có… tôi đứng đúng vị trí mà vẫn mờ.”\n\n"
                        + "Bác sĩ nghi ngờ liền kéo bảng đo thị lực lại gần hơn một chút:\n\n"
                        + "– “Được chưa? Ông thấy chữ gì không?”\n\n"
                        + "Ông lão nheo mắt, gật gù:\n\n"
                        + "– “À… hình như có cái gì đó rồi…”\n\n"
                        + "Bác sĩ mừng rỡ:\n\n"
                        + "– “Vậy ông đọc thử xem.”\n\n"
                        + "Ông lão nhìn kỹ một hồi rồi nói nhỏ:\n\n"
                        + "– “Tôi đọc không được, nhưng mà… bác sĩ ơi…”\n\n"
                        + "– “Sao vậy ông?”\n\n"
                        + "Ông lão nói tỉnh queo:\n\n"
                        + "– “Bảng này… bác sĩ để ngược rồi!”\n\n"
                        + "Bác sĩ đứng hình 5 giây, rồi thở dài:\n\n"
                        + "– “Vậy là bệnh của ông chưa chắc nặng… nhưng tôi thì chắc chắn cần khám lại!”",
                R.drawable.joke_icon_4
        ));
        jokes.add(new JokeAdapter.Joke(
                "Bác sĩ đoán bệnh quá nhanh",
                "Bệnh nhân than lạnh và bác sĩ phát hiện nguyên nhân...",
                "Truyện cười: “Bác sĩ đoán bệnh quá nhanh”\n\n"
                        + "Một bệnh nhân bước vào phòng khám và than:\n\n"
                        + "– “Bác sĩ ơi, người tôi lúc nào cũng thấy lạnh, kể cả khi trời nóng.”\n\n"
                        + "Bác sĩ vừa nhìn ông, gật đầu cái rụp:\n\n"
                        + "– “Tôi biết bệnh của ông rồi.”\n\n"
                        + "Bệnh nhân ngạc nhiên:\n\n"
                        + "– “Nhanh vậy sao? Tôi mắc bệnh gì ạ?”\n\n"
                        + "Bác sĩ đáp tỉnh queo:\n\n"
                        + "– “Ông… quên đóng cửa phòng khám đó. Gió thổi lùa vô lạnh là đúng rồi!”",
                R.drawable.joke_icon_5
        ));
        jokes.add(new JokeAdapter.Joke(
                "Thuốc bổ xíu nữa",
                "Bà cụ xin thuốc bổ và nhận được viên thuốc rất nhỏ...",
                "Truyện cười: “Thuốc bổ xíu nữa”\n\n"
                        + "Một bà cụ đến xin bác sĩ thuốc bổ.\n\n"
                        + "Bác sĩ hỏi:\n\n"
                        + "– “Cụ muốn khỏe phần nào?”\n\n"
                        + "Bà cụ nói:\n\n"
                        + "– “Tôi muốn khỏe toàn thân!”\n\n"
                        + "Bác sĩ đưa cho cụ một viên thuốc rất nhỏ.\n\n"
                        + "Bà cụ nhíu mày:\n\n"
                        + "– “Thuốc gì mà nhỏ xíu vậy, có tác dụng không?”\n\n"
                        + "Bác sĩ cười:\n\n"
                        + "– “Dạ có. Cụ uống viên này… để có sức uống thêm ba viên khác!”",
                R.drawable.joke_icon_6
        ));
        jokes.add(new JokeAdapter.Joke(
                "Nhịn ăn để giảm cân",
                "Cô gái hỏi bác sĩ cách giảm cân nhanh nhất...",
                "Truyện cười: “Nhịn ăn để giảm cân”\n\n"
                        + "Một cô gái đến hỏi bác sĩ:\n\n"
                        + "– “Thưa bác sĩ, em muốn giảm cân nhanh nhất thì phải làm sao?”\n\n"
                        + "Bác sĩ đáp:\n\n"
                        + "– “Rất đơn giản: ngày ăn 1 bữa, uống nước thật nhiều, không được động vào đồ ăn vặt.”\n\n"
                        + "Cô gái hỏi tiếp:\n\n"
                        + "– “Em phải làm vậy trong bao lâu ạ?”\n\n"
                        + "Bác sĩ thở dài:\n\n"
                        + "– “Làm đến khi… em không còn hỏi tôi câu này nữa.”",
                R.drawable.joke_icon_7
        ));
        jokes.add(new JokeAdapter.Joke(
                "Khám bệnh kiểu tiết kiệm",
                "Người đàn ông đau khắp người sau khi đọc hướng dẫn sử dụng thuốc...",
                "Truyện cười: “Khám bệnh kiểu tiết kiệm”\n\n"
                        + "Một người đàn ông đến gặp bác sĩ:\n\n"
                        + "– “Tôi bị đau lưng, đau chân, đau tay, nói chung đau hết.”\n\n"
                        + "Bác sĩ hỏi:\n\n"
                        + "– “Vậy trước đó anh có làm việc nặng không?”\n\n"
                        + "Anh ta đáp:\n\n"
                        + "– “Không ạ. Nhưng em có làm một việc rất mệt.”\n\n"
                        + "– “Việc gì?”\n\n"
                        + "– “Em đọc giấy hướng dẫn sử dụng thuốc đau lưng… dài quá nên đọc xong là đau thiệt luôn.”",
                R.drawable.joke_icon_8
        ));
        // Người dùng có thể thêm nhiều truyện khác tại đây trong tương lai.
        return jokes;
    }

    private void openJokeDetail(JokeAdapter.Joke joke) {
        Intent intent = new Intent(this, JokeDetailActivity.class);
        intent.putExtra(JokeDetailActivity.EXTRA_TITLE, joke.getTitle());
        intent.putExtra(JokeDetailActivity.EXTRA_CONTENT, joke.getContent());
        startActivity(intent);
    }
}