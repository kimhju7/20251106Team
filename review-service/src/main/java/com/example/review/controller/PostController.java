@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;

    @GetMapping("/{productId}")
    public List<Review> getReviews(@PathVariable Long productId) {
        return reviewService.getReviews(productId);
    }

    @GetMapping("/{productId}/count")
    public long getReviewCount(@PathVariable Long productId) {
        return reviewService.getReviewCount(productId);
    }

    @PostMapping("/{productId}")
    public Review addReview(@PathVariable Long productId, @RequestBody Map<String, String> body) {
        return reviewService.addReview(productId, body.get("content"));
    }
}
