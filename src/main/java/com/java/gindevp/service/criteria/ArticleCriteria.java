package com.java.gindevp.service.criteria;

import com.java.gindevp.domain.enumeration.ArticleStatus;
import com.java.gindevp.domain.enumeration.ArticleType;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.java.gindevp.domain.Article} entity. This class is used
 * in {@link com.java.gindevp.web.rest.ArticleResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /articles?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ArticleCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ArticleType
     */
    public static class ArticleTypeFilter extends Filter<ArticleType> {

        public ArticleTypeFilter() {}

        public ArticleTypeFilter(ArticleTypeFilter filter) {
            super(filter);
        }

        @Override
        public ArticleTypeFilter copy() {
            return new ArticleTypeFilter(this);
        }
    }

    /**
     * Class for filtering ArticleStatus
     */
    public static class ArticleStatusFilter extends Filter<ArticleStatus> {

        public ArticleStatusFilter() {}

        public ArticleStatusFilter(ArticleStatusFilter filter) {
            super(filter);
        }

        @Override
        public ArticleStatusFilter copy() {
            return new ArticleStatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter title;

    private StringFilter slug;

    private StringFilter summary;

    private ArticleTypeFilter articleType;

    private ArticleStatusFilter status;

    private InstantFilter publishedAt;

    private LongFilter agencyId;

    private LongFilter authorId;

    private Boolean distinct;

    public ArticleCriteria() {}

    public ArticleCriteria(ArticleCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.title = other.optionalTitle().map(StringFilter::copy).orElse(null);
        this.slug = other.optionalSlug().map(StringFilter::copy).orElse(null);
        this.summary = other.optionalSummary().map(StringFilter::copy).orElse(null);
        this.articleType = other.optionalArticleType().map(ArticleTypeFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(ArticleStatusFilter::copy).orElse(null);
        this.publishedAt = other.optionalPublishedAt().map(InstantFilter::copy).orElse(null);
        this.agencyId = other.optionalAgencyId().map(LongFilter::copy).orElse(null);
        this.authorId = other.optionalAuthorId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ArticleCriteria copy() {
        return new ArticleCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getTitle() {
        return title;
    }

    public Optional<StringFilter> optionalTitle() {
        return Optional.ofNullable(title);
    }

    public StringFilter title() {
        if (title == null) {
            setTitle(new StringFilter());
        }
        return title;
    }

    public void setTitle(StringFilter title) {
        this.title = title;
    }

    public StringFilter getSlug() {
        return slug;
    }

    public Optional<StringFilter> optionalSlug() {
        return Optional.ofNullable(slug);
    }

    public StringFilter slug() {
        if (slug == null) {
            setSlug(new StringFilter());
        }
        return slug;
    }

    public void setSlug(StringFilter slug) {
        this.slug = slug;
    }

    public StringFilter getSummary() {
        return summary;
    }

    public Optional<StringFilter> optionalSummary() {
        return Optional.ofNullable(summary);
    }

    public StringFilter summary() {
        if (summary == null) {
            setSummary(new StringFilter());
        }
        return summary;
    }

    public void setSummary(StringFilter summary) {
        this.summary = summary;
    }

    public ArticleTypeFilter getArticleType() {
        return articleType;
    }

    public Optional<ArticleTypeFilter> optionalArticleType() {
        return Optional.ofNullable(articleType);
    }

    public ArticleTypeFilter articleType() {
        if (articleType == null) {
            setArticleType(new ArticleTypeFilter());
        }
        return articleType;
    }

    public void setArticleType(ArticleTypeFilter articleType) {
        this.articleType = articleType;
    }

    public ArticleStatusFilter getStatus() {
        return status;
    }

    public Optional<ArticleStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public ArticleStatusFilter status() {
        if (status == null) {
            setStatus(new ArticleStatusFilter());
        }
        return status;
    }

    public void setStatus(ArticleStatusFilter status) {
        this.status = status;
    }

    public InstantFilter getPublishedAt() {
        return publishedAt;
    }

    public Optional<InstantFilter> optionalPublishedAt() {
        return Optional.ofNullable(publishedAt);
    }

    public InstantFilter publishedAt() {
        if (publishedAt == null) {
            setPublishedAt(new InstantFilter());
        }
        return publishedAt;
    }

    public void setPublishedAt(InstantFilter publishedAt) {
        this.publishedAt = publishedAt;
    }

    public LongFilter getAgencyId() {
        return agencyId;
    }

    public Optional<LongFilter> optionalAgencyId() {
        return Optional.ofNullable(agencyId);
    }

    public LongFilter agencyId() {
        if (agencyId == null) {
            setAgencyId(new LongFilter());
        }
        return agencyId;
    }

    public void setAgencyId(LongFilter agencyId) {
        this.agencyId = agencyId;
    }

    public LongFilter getAuthorId() {
        return authorId;
    }

    public Optional<LongFilter> optionalAuthorId() {
        return Optional.ofNullable(authorId);
    }

    public LongFilter authorId() {
        if (authorId == null) {
            setAuthorId(new LongFilter());
        }
        return authorId;
    }

    public void setAuthorId(LongFilter authorId) {
        this.authorId = authorId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ArticleCriteria that = (ArticleCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(title, that.title) &&
            Objects.equals(slug, that.slug) &&
            Objects.equals(summary, that.summary) &&
            Objects.equals(articleType, that.articleType) &&
            Objects.equals(status, that.status) &&
            Objects.equals(publishedAt, that.publishedAt) &&
            Objects.equals(agencyId, that.agencyId) &&
            Objects.equals(authorId, that.authorId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, slug, summary, articleType, status, publishedAt, agencyId, authorId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ArticleCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTitle().map(f -> "title=" + f + ", ").orElse("") +
            optionalSlug().map(f -> "slug=" + f + ", ").orElse("") +
            optionalSummary().map(f -> "summary=" + f + ", ").orElse("") +
            optionalArticleType().map(f -> "articleType=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalPublishedAt().map(f -> "publishedAt=" + f + ", ").orElse("") +
            optionalAgencyId().map(f -> "agencyId=" + f + ", ").orElse("") +
            optionalAuthorId().map(f -> "authorId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
