# Hướng nghiên cứu v3 — quyết định triển khai

Ngày chốt: 27/11/2026.

Trạng thái: chốt hướng và các nguyên tắc thiết kế. Chưa phải protocol xác nhận đã khóa đầy đủ; danh sách bug, cỡ mẫu, model, ngân sách và kế hoạch phân tích cụ thể phải được hoàn tất trước lần chạy chính. Chưa gọi API sinh test hoặc cài/chạy Defects4J trong quyết định này.

## 1. Câu hỏi nghiên cứu đã chốt

**Với cùng ngân sách, quy trình lập quy tắc kiểm thử trước rồi sinh test có cải thiện khả năng phát hiện lỗi lịch sử so với sinh test trực tiếp từ mã nguồn hay không?**

Phạm vi: sinh unit test hồi quy có sử dụng mã nguồn Java của phiên bản đã sửa. Phép đo chính là khả năng phân biệt phiên bản đã sửa với phiên bản có lỗi. Không diễn giải thành khả năng tìm lỗi chưa biết từ một hệ thống đang có lỗi, chứng minh đúng đặc tả, hoặc ưu thế cho mọi mô hình/dự án.

Tên làm việc: **Does Explicit Test Planning Improve LLM-Generated Regression Tests Under a Fixed Budget?** Tên này chỉ mô tả câu hỏi, không mặc định phương pháp có lợi.

## 2. Dữ liệu và benchmark

- Chọn **Defects4J** làm nguồn benchmark chính, sử dụng các cặp buggy/fixed và metadata chính thức; khóa một revision framework cụ thể khi triển khai.
- Pilot bắt đầu với **Apache Commons Lang (Lang)**. Hai dự án tiếp theo được chọn là **Apache Commons Math (Math)** và **Apache Commons CLI (Cli)**, theo điều kiện tái lập môi trường đã định trước. Đây là danh sách dự án dự kiến, không phải tuyên bố đã build thành công.
- Chỉ dùng bug đang hoạt động trong revision được khóa. Build, test tái hiện gốc, môi trường Java và timezone phải được kiểm tra trước khi sinh test.
- Lập manifest lựa chọn bug bằng tiêu chí tái lập và phạm vi unit test; không chọn theo kết quả I/B2. Ghi tất cả trường hợp bị loại và lý do.
- Tách bug dùng để phát triển prompt/pipeline khỏi bug dùng đánh giá chính; không dùng kết quả tập chính để sửa prompt rồi chạy lại chọn kết quả thuận lợi.
- Giao một lớp đích và ngữ cảnh liên quan được trích theo quy tắc chung. Nếu lớp đích được chọn bằng metadata sửa lỗi của benchmark, công bố rõ đây là bài toán **đã biết lớp đích**, không phải tìm vị trí lỗi trên toàn repository. Không cấp dòng sửa, diff hoặc patch.
- Một repository chỉ là pilot. Đánh giá chính phải báo từng dự án; số bug và số dự án cuối cùng phụ thuộc phân tích cỡ mẫu và khả năng tái lập, không được gọi sẵn là đủ power.

## 3. Các điều kiện so sánh

| Ký hiệu | Quy trình | Vai trò |
|---|---|---|
| B2 | Nhận mã nguồn/ngữ cảnh rồi sinh JUnit trực tiếp trong một bước | Đối chứng chính |
| I | Nhận cùng ngữ cảnh; sinh danh sách mục tiêu/quy tắc kiểm thử; bước sau sinh JUnit dựa trên danh sách đó | Can thiệp chính |
| H | Bộ test gốc của dự án/benchmark ở revision tương ứng | Mốc tham chiếu mô tả, không phải đáp án để so độ giống |

- I và B2 dùng cùng model/configuration, lớp đích, ngữ cảnh, framework test và trần chi phí/thời gian theo mỗi công việc. Ngân sách I bao gồm cả bước lập quy tắc.
- Ghi thực chi và latency từng attempt; không coi đặt cùng maxOutputTokens cho từng lời gọi là đã cân bằng tổng ngân sách.
- Không thêm bước sửa test tự động trong so sánh đầu tiên; trừ khi một chính sách sửa chung được định nghĩa và tính ngân sách cho cả hai trước khi khóa protocol.
- Retry vận chuyển được quy định chung trước; không tùy ý tái sinh vì test chất lượng thấp. Kiểm tra ID/cấu trúc ở I phải báo lỗi đúng loại; không thay đổi cách lọc sau khi biết điểm.
- H không được nằm trong test runtime khi đo khả năng phát hiện lỗi của I/B2 riêng. Có thể báo H+I và H+B2 như phân tích bổ sung tách biệt.
- Không cần B0/B1 trong so sánh chính v3.

So sánh này đánh giá **hai workflow dưới cùng ngân sách**. Vì số bước và sản phẩm trung gian khác nhau, không tự quy chênh lệch cho một cơ chế riêng như reconciliation hoặc kỹ thuật lập kế hoạch. Một đối chứng hai lượt sinh/rà soát không có catalog quy tắc chỉ được thêm dưới dạng nghiên cứu cơ chế có kế hoạch riêng, nếu sau đó cần và đủ nguồn lực.

## 4. Đầu vào được phép và thông tin phải giấu

LLM được xem mã nguồn fixed của lớp đích, dependencies/ngữ cảnh cần thiết theo quy tắc cố định, tài liệu API trong phạm vi đã chọn và scaffold JUnit không chứa đáp án.

Không đưa vào prompt hoặc công cụ truy cập của model: test đánh giá H, test tái hiện lỗi, patch/diff, phiên bản buggy, issue mô tả lỗi đích, nội dung oracle đánh giá, metadata tên bug có thể tra cứu hoặc kết quả phát hiện lỗi của lần chạy trước.

Mã bug và ánh xạ revision vẫn được giữ trong manifest đánh giá nội bộ. Không cho model tự duyệt repository test, lịch sử Git hoặc web trong tác vụ sinh test.

Giấu thông tin trong prompt không chứng minh benchmark chưa từng xuất hiện trong dữ liệu huấn luyện. Công bố nguy cơ ghi nhớ dữ liệu công khai; không gọi đây là benchmark không rò rỉ. Bất kỳ kiểm tra ô nhiễm dữ liệu nào phải được mô tả theo đúng những gì đã làm.

## 5. Thực thi và kết quả chính

Mỗi bộ test sinh ra được lưu nguyên bản; biên dịch và chạy trong checkout cô lập, có cùng chính sách môi trường. Không sửa tay đầu vào, assertion hoặc mã test để đạt điểm.

Một lần sinh được tính là **phát hiện lỗi lịch sử** khi bộ test chạy đạt trên fixed và có thất bại ổn định trên buggy do khác biệt hành vi liên quan đến lỗi; lỗi build, thiếu dependency, timeout hoặc lỗi môi trường không được tính là phát hiện lỗi. Cần kiểm tra khả năng chuyển test qua hai revision; không dùng kết quả không biên dịch như oracle phát hiện lỗi.

Phải kiểm tra lặp về độ ổn định theo quy tắc sẽ khóa trước main run. Cách xác nhận thất bại liên quan lỗi, người đánh giá và che nhãn điều kiện phải được ghi lại; không nhận là đã có thẩm định độc lập khi chưa thực hiện.

**Chỉ số chính:** xác suất một công việc sinh test phát hiện được bug đích trong ngân sách, báo chênh lệch I−B2 theo điểm phần trăm. Công việc được lên lịch là một cặp bug × repetition × condition; bug đích là đơn vị nội dung, repetition là đo lặp và các bug được nhóm theo dự án.

- Giữ tất cả công việc được lên lịch trong báo cáo. Không trả bộ test sử dụng được trong ngân sách là không bàn giao được phát hiện lỗi trong chỉ số vận hành này.
- Tách rõ API/network failure, parse, compile, fixed-failing, flaky, stable-no-detection và detection.
- Không gán chất lượng tiềm ẩn của đầu ra không tồn tại bằng 0. Báo chất lượng có điều kiện trên các lượt có test, failure breakdown và phân tích độ nhạy riêng.
- Không gộp các repetitions thành một suite duy nhất rồi dùng điểm đó như kết quả độc lập của từng repetition. Union/pass@k nếu có là chỉ số khác với ngân sách k lượt, phải ghi riêng.

Chỉ số phụ: compile/pass rate trên fixed, branch coverage, mutation score với cùng mutant set nếu pipeline phù hợp, token/chi phí/thời gian, và đóng góp thêm khi gộp với H. Không đổi chỉ số chính sang chỉ số có kết quả đẹp hơn.

Vì H có thể chứa chính test tái hiện lỗi đã biết, tỷ lệ phát hiện của H có thể cao do cách benchmark được xây dựng. Không diễn giải phép so H với test sinh tự động như một thí nghiệm công bằng về năng lực con người và LLM. H dùng để tham chiếu, kiểm tra môi trường và đánh giá bổ sung trên các phép đo thích hợp.

## 6. Tiêu chí kết luận và cỡ mẫu

- Chốt một biên khác biệt thực tiễn δ trước main run. Mức **5 điểm phần trăm** chỉ là ứng viên lập kế hoạch; phải có lý do gắn với giá trị phát hiện thêm lỗi và chi phí trước khi khóa, không thay đổi theo kết quả.
- Kết luận tốt hơn/kém hơn thực tiễn phải đối chiếu độ bất định của I−B2 với +δ/−δ theo quy tắc suy luận được định trước.
- Tương đương nghĩa là loại trừ được chênh lệch vượt hai biên thực tiễn bằng kiểm định/khoảng phù hợp thiết kế. p lớn hơn 0,05 của kiểm định khác biệt không đủ để tuyên bố tương đương.
- Báo trường hợp chênh lệch nhỏ nhưng đo chính xác như một hiệu ứng nhỏ có thể đồng thời nằm trong vùng tương đương thực tiễn. Không biến “có ý nghĩa thống kê” thành “đáng kể thực tế”.
- Phân tích phải ghép cặp theo bug, giữ cấu trúc repetition lồng trong bug và project. Nhiều repetitions hay nhiều test không tạo thêm dự án độc lập; chỉ vài dự án không cho phép khái quát mọi dự án Java.
- Tính số bug/repetitions và khả năng phát hiện khác biệt/tương đương bằng mô phỏng theo endpoint nhị phân có ghép cặp và phân tầng. Mục tiêu lập kế hoạch là power 90% ở các kịch bản được chỉ định, không phải đảm bảo kết luận dứt khoát.
- Không dùng trực tiếp độ biến động coverage MTD-12 như thể đó là độ biến động bug detection trên Defects4J. Cần pilot endpoint mới và phân tích độ nhạy tham số.
- Khóa estimator, cách cân trọng số dự án/bug, interval/test, xử lý nhiều phép so sánh, missingness, lịch chạy, giới hạn nguồn lực và quy tắc dừng trước main run. Phân tích phụ chỉ mang tính khám phá nếu chưa được định trước.
- Không chạy nối thêm mẫu rồi liên tục xem p-value đến khi vừa ý; chỉ mở rộng theo kế hoạch tuần tự hợp lệ đã khóa hoặc một nghiên cứu tiếp theo được ghi riêng.

Chưa có kết quả power hoặc cỡ mẫu chính được tính trong quyết định này. Không hứa chắc một trong ba kết luận; trường hợp dữ liệu chưa đủ chính xác vẫn phải được báo.

## 7. Vai trò của kết quả cũ và định vị bài

MTD-12/v2 được giữ nguyên như nghiên cứu khám phá trước đó; không gộp với Defects4J để tăng n hoặc tiếp tục giữ tên gọi requirements-only cho v3. Chưa sửa manuscript, PDF, mã chạy hoặc số liệu v2 khi mới chốt hướng.

Đóng góp dự kiến là một so sánh thực nghiệm minh bạch về đánh đổi giữa lập quy tắc trước và sinh trực tiếp, trên lỗi lịch sử của dự án thật và dưới ngân sách chung. Không nhận là đầu tiên sinh test từ mã nguồn hoặc là phát minh mới chỉ vì sử dụng Defects4J. So sánh full text công trình gần nhất là hạng mục bắt buộc trước khi viết claim mới.

## 8. Thứ tự triển khai

1. Khảo sát môi trường local, khóa revision Defects4J và tái lập một cặp bug Lang cùng test gốc. Bước này chưa được thực hiện trong quyết định hiện tại.
2. Viết manifest lựa chọn dự án/bug, bộ trích ngữ cảnh, scaffold test và bộ chạy hai revision; kiểm tra bằng test viết sẵn/đối chứng local trước khi gọi model.
3. Soạn prompt B2/I và protocol phát triển; tách tập development khỏi main. Chọn model khả dụng và tính trần chi phí dự kiến.
4. Chỉ chạy pilot sinh test khi có ngân sách mới đã được cho phép. Trần 400 request của đợt v2 không tự trở thành ngân sách còn lại hoặc ngân sách mới cho v3.
5. Dùng pilot để kiểm tra pipeline, tính cỡ mẫu và khả thi; khóa protocol xác nhận trước main run. Nếu nguồn lực không đủ cho precision cần thiết, thu hẹp phạm vi và báo giới hạn thay vì hứa kết luận chắc chắn.
6. Chạy main một lần theo lịch và quy tắc khóa; lưu tất cả attempts và kết quả từng bug/repetition; viết lại câu hỏi/phương pháp/kết quả trong bài theo đúng v3 sau khi có dữ liệu.

## 9. Căn cứ phương pháp đã kiểm tra

- Defects4J, README chính thức của repository `rjust/defects4j`, kiểm tra ngày 27/11/2026: cặp buggy/fixed, dự án Lang/Math/Cli, test tái hiện lỗi, Java/timezone và thông tin tái lập.
- Schäfer et al., *An Empirical Evaluation of Using Large Language Models for Automated Unit Test Generation*, arXiv:2302.06527: bối cảnh sinh test từ mã nguồn và đánh giá thực thi; không dùng số liệu nghiên cứu đó làm kết quả của dự án này.
- TestGenEval, README chính thức `facebookresearch/testgeneval`: đánh giá bằng thực thi, coverage/mutation và cải thiện trên bộ test có sẵn.
- Lakens (2017), *Equivalence Tests: A Practical Primer for t Tests, Correlations, and Meta-Analyses*, DOI:10.1177/1948550617697177: biên tương đương có ý nghĩa và không suy tương đương từ kết quả không có ý nghĩa thống kê. Không áp dụng máy móc công thức t-test vào endpoint bug detection phân tầng.
- Lakens (2022), *Sample Size Justification*, DOI:10.1525/collabra.33267: tính cỡ mẫu theo mục tiêu suy luận/độ chính xác.
- Huang et al., *Benchmarking LLMs for Unit Test Generation from Real-World Functions*, DOI:10.1145/3805043, bản tác giả tại UCL Discovery record 10223971: rủi ro contamination của benchmark sinh test công khai.
