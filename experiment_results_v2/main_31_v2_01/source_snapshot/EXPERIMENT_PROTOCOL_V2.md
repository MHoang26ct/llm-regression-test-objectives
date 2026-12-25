# Protocol v2 — sửa phép đo trước khi đánh giá phương pháp

## Trạng thái và phạm vi

Protocol nội bộ, chưa đăng ký trước trên dịch vụ công khai. Dữ liệu 20261115 là pilot có coverage không hợp lệ; giữ nguyên theo `conference_results/legacy_20261115_sha256.json`. Không gộp pilot cũ vào kết quả v2. PC-01/Petclinic là development case; MTD-12 là benchmark tổng hợp đã được xem trong quá trình phát triển, không gọi là tập kiểm định độc lập chưa từng thấy.

Người dùng cho phép tối đa **400 HTTP request tới model**, bao gồm retry, trong đợt công việc này. Không tự tăng hạn mức. Không công khai artifact hoặc upload dịch vụ bên ngoài khi chưa được yêu cầu.

## Câu hỏi và điều kiện

RQ chính: trên benchmark hiện có, quy trình hai giai đoạn có thay đổi validated rule coverage so với prompting một giai đoạn không?

- B0: generic.
- B1: kỹ thuật chính.
- B2: nhiều kỹ thuật, một giai đoạn.
- I: nhiều kỹ thuật, rule derivation rồi test derivation/reconciliation.

Cùng requirement, schema test, model và cấu hình sinh cho các điều kiện. Không tiết lộ gold rules hoặc đáp án Java cho model. Chỉ cung cấp giao diện input/output cần để tạo test. I dùng thêm call nên đây không phải so sánh ngang ngân sách; báo cost, không quy mọi khác biệt cho staging. Không có ablation riêng reconciliation nên không suy luận cơ chế reconciliation.

## Điều kiện trước khi gọi model

1. Test rỗng, sai input/oracle và tham chiếu ID không tồn tại bị từ chối.
2. Gold predicates được đối chiếu đặc tả, không chỉ sao chép hành vi Java. Mâu thuẫn spec–implementation phải ghi nhận, không sửa expected để test pass.
3. Bộ chuyển JSON sang thực thi không tự thêm input, oracle hoặc sửa test model.
4. Kiểm tra local cho cả EP/BVA, DTT, STT và hybrid.
5. Manifest lưu hash source, prompt, schema, model, cấu hình, seed và lịch chạy trước execution. Mọi attempt lưu riêng, không chứa API key.

## Pilot và lần chạy chính

Pilot tối đa 30 request, 3 unit đại diện R01, R04, R07, một repetition, bốn điều kiện. Đây là kiểm tra pipeline, không kiểm định ưu thế. Có thể dùng kết quả để sửa schema/prompt; mọi sửa phải có phiên bản mới. Pilot không gộp vào lần chạy chính.

### Amendments trước lần chạy chính

- Pilot `pilot_v2_01` dùng bản ban đầu, trước khi thêm interface notes. Các quy ước snapshot/output chưa đủ rõ, nên không dùng pilot này làm kết quả chính.
- Sau kiểm tra tích hợp, bổ sung interface conventions cho TẤT CẢ điều kiện để mô tả observable fields bắt buộc, đơn vị phần trăm, constructor state và cách tiếp tục sau declared exception. Không cung cấp gold IDs, gold test values hoặc predicate coverage. Các quy ước này chuẩn hóa benchmark tổng hợp, không phải thuộc tính của một API production.
- Primary coverage bỏ qua rule IDs, chỉ chấm input/precondition/oracle. Structural traceability và strict artifact validity báo riêng, tránh làm lợi/hại I chỉ vì có thêm artifact.
- Pilot tích hợp kế tiếp bổ sung R10 để kiểm tra action union/state snapshots. Tổng pilot được phép tăng tới 60 request TRONG trần 400 đã được người dùng cho phép, không tăng tổng ngân sách. Lần chạy chính vẫn nhắm 5 repetitions nếu đủ số request còn lại; không vượt trần để bù lỗi dịch vụ.
- Stage 1 yêu cầu evidence là substring nguyên văn của requirement và ID duy nhất. Vi phạm được ghi lỗi validation, không tự sửa/call sửa prompt. Đây là điều kiện hệ thống, không phải bằng chứng semantic truth.
- CI mô tả bằng percentile bootstrap 10.000 lần trên paired unit differences, seed 20261119; không bootstrap từng test như mẫu độc lập.
- PIT được phép trên pooled eligible suites theo điều kiện, không gọi là repeated-run mutation effect. Chỉ test có oracle được evaluator xác nhận và pass reference Java được dùng. Báo tỷ lệ bị loại, common mutant identity và tất cả status. Dự án PIT tạm không chứa handwritten benchmark tests. Chưa thực thi thì không có số liệu.

### Đổi model trước đợt chính, 2026-11-20

Người dùng đã cho phép đổi model khi 3.5 Flash-Lite liên tục 503, vẫn giữ tổng trần 400 request. Model discovery trực tiếp qua API được lưu ở `experiment_results_v2/model_discovery_01/models.json`; request GET này cũng được trừ ngân sách. Chọn **gemini-2.5-flash-lite** vì có trong danh sách tài khoản, là phiên bản có tên cố định thay vì alias latest, và có mức giá text standard được xác minh là USD 0.10/triệu input tokens, USD 0.40/triệu output tokens tại trang pricing chính thức ngày 2026-11-20. Đây không phải bảo đảm hóa đơn hoặc availability. Không chọn model theo kết quả ưu thế của I.

Các pilot 3.5 và schema probe được giữ riêng, không gộp với model mới. Cho phép thêm tối đa 20 request pilot 2.5 trong trần tổng, trước đợt chính dự kiến 300 nominal calls. Vì thế hạn mức phát triển không còn là 60, nhưng trần tổng **không thay đổi**. Đợt chính dùng DUY NHẤT model 2.5 cho mọi điều kiện và repetitions, với chính sách retry đã khóa trong manifest. Nếu model không khả dụng hoặc schema không tương thích, dừng thay vì trộn model giữa đợt.

Schema xuất ra hiện ghi type rõ cho enums/const, đặc biệt trường nullable. Một compatibility probe đã trả được expected exception null đúng yêu cầu; probe đó không phải dữ liệu chất lượng. Source snapshot của mỗi lần chạy giữ đúng phiên bản prompt/schema/evaluator, và các thay đổi sau pilot không được diễn giải thành validation hồi tố của pilot cũ.

### Kết quả kiểm tra availability và lựa chọn cuối trước đợt chính

Model 2.5 Flash-Lite có trong list nhưng generateContent trả 404 (không còn cho tài khoản mới), nên KHÔNG được dùng cho đợt chính. Pilot thất bại lưu nguyên; runner bổ sung fail-fast cho HTTP 400/401/403/404 để không lặp toàn lịch với lỗi cấu hình vĩnh viễn.

Chuyển lựa chọn sang **gemini-3.1-flash-lite**. Direct availability/schema probe trả 200 và nullable exception đúng; đây không phải phép so sánh phương pháp. Giá standard text kiểm tra cùng trang chính thức là USD 0.25/triệu input tokens và USD 1.50/triệu output tokens (2026-11-20). Chạy pilot phức tạp R07/R10 tối đa 10 calls, sau đó mới khóa đợt chính. Không gộp bất kỳ pilot/model nào vào đợt chính. Không tăng tổng trần 400.

Đợt chính dự kiến 5 repetitions trên 12 unit với model 3.1 cho cả bốn điều kiện, nhiệt độ 0.7, maxOutputTokens 4096, seed lịch 20261119. Cho phép tối đa một retry mỗi stage, nhưng dừng cứng ở số request còn lại trong ledger; không tăng hạn mức để bù missing. Quality conditional và completion được báo song song. Không chọn lại model theo coverage sau pilot.

Pilot 3.1 hoàn tất 7/8 suite; không có HTTP error trong 9 call. Suite còn lại dừng do evidence không nguyên văn ở Stage 1, không phải lỗi dịch vụ. Toàn bộ 35 test trong 7 suite sinh được đã chạy đúng trên Java không chỉnh input/oracle. Các con số này là gate tích hợp của pilot, không gộp với kết quả chính hoặc dùng chọn ưu thế phương pháp.

Trước đợt chính bổ sung sensitivity bounds cho missing quality: mỗi missing ratio có thể nằm trong [0,1], tính cận dưới/trên sau khi cân bằng requirement và repetitions theo lịch. Đây không phải imputation bằng 0/1 và không phải confidence interval. Báo bounds cùng conditional estimate để không giấu attrition.

Sau khi pilot đạt, dự kiến 5 repetitions × 12 units × (1 + 1 + 1 + 2 calls) = 300 calls không tính retry. Đây là mức lặp khả thi theo ngân sách, không phải bảo đảm statistical power. Giới hạn lần chạy chính bằng 400 trừ số attempt pilot đã dùng, tối đa 370. Không tiếp tục retry ngoài hạn mức; báo incomplete nếu hết ngân sách. Nếu pipeline còn lỗi, ưu tiên sửa thay vì tiêu hết ngân sách.

Xáo trộn lịch điều kiện/unit/repetition với seed ghi trong manifest. Không chọn seed theo hiệu quả. Retry chỉ theo chính sách runner đã khóa; ghi đủ lỗi dịch vụ, lỗi parse, lỗi schema. Không chọn lần chạy tốt nhất hoặc thay kết quả lỗi âm thầm.

## Định nghĩa kết quả

- Completion: số job sinh payload thành công / tổng job dự kiến; phân biệt transport, parse và validation.
- Validated rule coverage: số gold rules có test thỏa input/precondition và oracle / số gold rules đủ tiêu chí đánh giá. Không tìm chuỗi trên toàn bộ JSON.
- Executable-test rate: số test được chuyển và thực thi không chỉnh tay / số test đã sinh. Tách thực thi được với assertion pass.
- Traceability structural: ID tồn tại và không trùng lặp bất hợp lệ. Không coi đó là semantic correctness. Baseline không có rule artifact được ghi not applicable, không tính là kém hơn I.
- Mutation/fault detection: chỉ báo khi có suite từng condition và cùng subject/mutant denominator. Test sai trên reference không được coi là phát hiện mutant. Chưa có execution artifact thì chưa có kết quả.
- Cost: tokens/latency/completion, có ghi giới hạn metadata ở attempts thất bại.

Quality khi API thất bại là missing, không phải 0. Có thể báo thêm end-to-end utility tính failure riêng, nhưng phải đặt tên khác và công bố quy tắc. Payload sinh thành công nhưng không có test hợp lệ được ghi invalid; không âm thầm loại để nâng quality.

## Phân tích

Giữ ratio chưa làm tròn cho tính toán. Requirement là đơn vị ghép cặp; các repetitions lồng trong requirement, không coi 60 observations là 60 requirement độc lập. Báo kết quả từng unit, từng repetition, completion và missingness trước aggregate. So sánh chính I–B2; I–B0 và I–B1 là phụ. Nhóm logic chỉ ba unit, trình bày mô tả.

Effect size chính là chênh lệch coverage theo điểm phần trăm, aggregate per-unit trên repetitions, kèm uncertainty có giữ cấu trúc unit. Không dùng Cliff's delta độc lập để thay thế paired effect. Không tuyên bố vượt trội chỉ vì mean lớn hoặc lựa chọn phép kiểm định thuận lợi. Nếu missingness làm mất pairing, báo mẫu số và sensitivity, không impute quality bằng 0.

## Điều kiện nộp

- Dữ liệu gốc cũ giữ nguyên; kết quả mới có provenance và kiểm tra tái lập.
- Không còn claim dùng metric invalid, 100% PIT không có artifact, public archive không có URL.
- Bảng sinh từ cùng nguồn; MD/TeX/PDF đồng bộ.
- PDF không có nội dung tràn/cắt; xem từng trang.
- Đối chiếu full text nghiên cứu gần nhất và ghi rõ phần chưa kiểm chứng.
- Chấm thủ công độc lập/đánh giá semantic traceability chưa thực hiện thì ghi giới hạn, không tự gọi là blind validation.
